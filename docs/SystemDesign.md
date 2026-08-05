# System Design - ThirdEye

This document outlines the software design patterns, runtime sequences, and user navigation paths of the ThirdEye application.

---

## Design Patterns

ThirdEye utilizes several fundamental software design patterns:

1. **Model-View-Controller (MVC)**:
   - **Views**: Defined in XML format using `.fxml` files (e.g. `login_screen.fxml`, `dashboard.fxml`).
   - **Controllers**: Java classes corresponding to each FXML view (e.g. `Login_screenController.java`, `DashboardController.java`) containing event handling and UI update logic.
   - **Models**: Simple POJOs such as `MatchResult.java` that carry data between components.

2. **Utility/Singleton Access (Configuration & Database Connection)**:
   - `AwsConfig.java` acts as a static provider/utility to retrieve S3 and Rekognition client instances dynamically.
   - `connectdb.java` provides a static connection provider for SQLite.

3. **Background Worker Threading**:
   - Time-consuming network requests (such as S3 uploads and AWS Rekognition search pipelines) are decoupled from the main JavaFX application thread. The application uses `new Thread(() -> { ... }).start()` and `Platform.runLater()` to execute background network calls without locking up the user interface.

---

## Runtime Sequence Diagram

The sequence diagram illustrates how an operator logs in, creates/compiles a suspect sketch, saves it, and invokes face recognition.

```mermaid
sequenceDiagram
    autonumber
    actor Operator as Operator
    participant UI as JavaFX Client
    participant Controller as DashboardController
    participant Matcher as FaceMatcher
    participant AWS as AWS Rekognition
    participant S3 as AWS S3 Bucket
    participant DB as SQLite DB

    Operator->>UI: Launch Application (Splash & Login)
    UI->>DB: Query Admin Credentials
    DB-->>UI: Return Auth Success
    UI->>Operator: Present Main Menu
    Operator->>UI: Select Sketch Composer Option
    UI->>Operator: Display Drawing Canvas & Face Parts Toolkit
    Operator->>UI: Drag and Composite Face Parts (Hair, Eyes, Nose)
    Operator->>UI: Click "Compare" Button
    UI->>Controller: trigger onCompare()
    Controller->>UI: Capture Canvas Image Snapshot
    UI-->>Controller: Return local PNG File Path
    Controller->>Matcher: searchFace(localFilePath)
    Note over Matcher: Convert PNG to Byte Array
    Matcher->>AWS: searchFacesByImage(Collection ID, Bytes, maxFaces=10)
    AWS-->>Matcher: Return FaceMatch Candidate List
    Note over Matcher: Filter Matches (Similarity >= 90%)
    alt Match Found above 90%
        Matcher->>S3: fetchCriminalImage(ExternalImageID)
        S3-->>Matcher: Return S3 Image Bytes
        Matcher-->>Controller: Return MatchResult (suspect details + image bytes)
        Controller->>UI: Load ResultView.fxml & display Suspect Card
    else No Match Found
        Matcher-->>Controller: Return null
        Controller->>UI: Show "No Suspect Matches Found" Dialog
    end
```

---

## User Flow Diagram

The flowchart shows the step-by-step path an operator navigates through the application.

```mermaid
graph TD
    Start([App Launch]) --> Splash[Splash Screen - 5s Delay]
    Splash --> Login[Login View]
    Login --> IP_MAC[Fetch IP & MAC Address Audit Info]
    IP_MAC --> InputCreds[Enter Email & Password]
    InputCreds --> ClickLogin{Verify Credentials?}
    ClickLogin -->|No| ShowError[Display Error Message] --> InputCreds
    ClickLogin -->|Yes| GenerateOTP[Generate 4-Digit OTP]
    GenerateOTP --> SendEmail[Send OTP via SMTP to Admin Email]
    SendEmail --> OTPVerify[Enter OTP]
    OTPVerify --> OTPCheck{OTP Correct?}
    OTPCheck -->|No| ShowOTPError[Show OTP Error] --> OTPVerify
    OTPCheck -->|Yes| Menu[Main Menu]
    
    Menu -->|Compose Sketch| Composer[Dashboard Canvas]
    Menu -->|Upload Sketch| Upload[Upload Screen]
    
    Composer --> Draw[Compose Face from Parts]
    Draw --> ClickCompare[Click Compare]
    ClickCompare --> AWS_Search[Query AWS Rekognition Collection]
    
    Upload --> BrowseFile[Browse Local File System]
    BrowseFile --> ClickUpload[Upload to S3 & Index]
    ClickUpload --> S3_Index[Upload & Index in Rekognition]
    
    AWS_Search --> MatchThreshold{Match found >= 90%?}
    MatchThreshold -->|Yes| SuspectCard[Show Suspect Details & S3 Photo]
    MatchThreshold -->|No| AlertNoMatch[Show 'No Suspect Found' Alert]
    
    S3_Index --> ShowDone[Show Indexing Success Notification]
```
