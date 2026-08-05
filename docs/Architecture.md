# System Architecture - ThirdEye

ThirdEye is an AI-Powered Criminal Face Recognition System designed to assist law enforcement agencies. The system allows operators to compose digital face sketches using a built-in canvas toolkit or upload pre-existing sketches, which are then matched against a database of criminal mugshots using Amazon Web Services (AWS) Rekognition and S3.

---

## Overall System Architecture

The application is structured as a desktop client interacting with a local SQLite database for administration/operator auditing and utilizing AWS cloud services for advanced image recognition.

```mermaid
graph TD
    %% Client Layer
    subgraph Client ["Client Desktop Environment"]
        UI[JavaFX UI Desktop Application]
        Canvas[Interactive Sketch Canvas]
        LocalDB[(SQLite Local DB)]
    end

    %% Cloud Integration Layer
    subgraph AWS ["AWS Cloud Platform"]
        S3[AWS S3 Bucket]
        Reko[AWS Rekognition Service]
    end

    %% Connections
    UI -->|1. Draw/Save Sketch| Canvas
    UI -->|2. Operator Auth & Audit| LocalDB
    UI -->|3. Upload Suspect Photo & Search| S3
    UI -->|4. Index / Compare Request| Reko
    Reko -.->|5. Fetch Image Reference| S3
    Reko -->|6. Return Similarity Matches| UI
```

---

## Component Diagram

ThirdEye is composed of several modules which handle distinct aspects of the system: configuration, GUI management, local database connection, S3 storage integration, and Rekognition face analysis.

```mermaid
classDiagram
    class ThirdEyeV2 {
        +main(args: String[])
        +start(stage: Stage)
    }
    class splash_screenController {
        +initialize(url: URL, rb: ResourceBundle)
    }
    class Login_screenController {
        +initialize(url: URL, rb: ResourceBundle)
        -Login() String
        -Sendotp() void
        -handleButtonAction(event: ActionEvent)
    }
    class MenuController {
        -sketch(event: MouseEvent)
        -upload(event: MouseEvent)
    }
    class DashboardController {
        -onCompare(event: MouseEvent)
        +save_img() String
    }
    class Upload_sketchController {
        -handleBrowseButtonAction(event: ActionEvent)
        -handleUploadButtonAction(event: ActionEvent)
    }
    class connectdb {
        +ConnectDB() Connection
    }
    class AwsConfig {
        +BUCKET_NAME : String
        +COLLECTION_ID : String
        +AWS_REGION : Region
        +getS3Client() S3Client
        +getRekognitionClient() RekognitionClient
    }
    class FaceMatcher {
        +searchFace(imagePath: String) MatchResult
    }
    class S3ImageFetcher {
        +fetchCriminalImage(externalId: String) byte[]
    }
    class ResultController {
        +setMatchData(result: MatchResult)
    }

    ThirdEyeV2 --> splash_screenController : Launches
    splash_screenController --> Login_screenController : Transitions
    Login_screenController --> connectdb : Uses for Auth
    Login_screenController --> MenuController : Moves to
    MenuController --> DashboardController : Option 1 (Canvas Composer)
    MenuController --> Upload_sketchController : Option 2 (Upload Sketch)
    DashboardController --> FaceMatcher : Triggers Matcher
    Upload_sketchController --> AwsConfig : Uploads & Indexes
    FaceMatcher --> AwsConfig : Queries AWS Rekognition
    FaceMatcher --> S3ImageFetcher : Downloads Suspect Mugshot
    DashboardController --> ResultController : Opens UI Results
```

---

## System Components Description

1. **JavaFX Client App**: Runs on the operator's local workstation. Built with JavaFX and styled using CSS.
2. **Local Auditing & Auth (SQLite)**: Verifies operator login credentials and logs operator network details (IP & MAC addresses) to verify and audit system access.
3. **AWS S3 Storage**: Hosts criminal mugshots in the `database/` prefix and stores uploaded sketch queries under the `sketches/` prefix.
4. **AWS Rekognition Collection**: Indexes facial features from criminal mugshots and performs vector searches with a strict confidence/similarity filtering threshold.
