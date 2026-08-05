# JavaFX User Interface Design - ThirdEye

ThirdEye uses a rich, desktop-native user interface built with JavaFX, styled via cascading stylesheets (CSS), and designed using SceneBuilder.

---

## 1. Views and Controllers

The user interface code is structured as follows:

| FXML Layout File | CSS Stylesheet | Controller Class | Description |
| --- | --- | --- | --- |
| `splash_screen.fxml` | - | `splash_screenController.java` | Undecorated window displaying a splash logo for 5 seconds. |
| `login_screen.fxml` | `login_screen.css` | `Login_screenController.java` | Credentials verification and SMTP-based two-factor authentication (OTP). |
| `menu.fxml` | `menu.css` | `MenuController.java` | Navigation portal between composite drawing and image uploads. |
| `dashboard.fxml` | `dashboard.css` | `DashboardController.java` | Interactive face sketch constructor. |
| `upload_sketch.fxml`| `upload_sketch.css`| `Upload_sketchController.java`| File system examiner to index and upload pre-rendered sketches. |
| `ResultView.fxml` | `style.css` | `ResultController.java` | Interactive Suspect Profile viewer displaying AWS Match metadata and original mugshot. |

---

## 2. Interface Breakdown

### A. Splash Screen
Loads an undecorated view containing `splash.jpg`. Instantiates a background thread that sleeps for 5 seconds before opening the Login window.

### B. Login and Verification
Features inputs for Email, Password, and a dynamic 2FA OTP input field.
1. The login screen displays client workstation network audit data (IP address, MAC address, and network interface name).
2. When the user submits correct database credentials, a 4-digit OTP code is generated, sent to the operator's registered email via Gmail SMTP, and the OTP text field becomes visible.
3. Upon entering the correct OTP, the main menu loads.

### C. Menu Portal
A clean dashboard offering the operator two paths:
- **Interactive Sketch Drawing**: Navigate to the drawing board canvas.
- **Direct Sketch Upload**: Browse local files to upload and index an external sketch.

### D. Sketch Composer (Canvas)
The composite drawing workbench consists of:
- **Guideline Pane**: Drawing boundary markers.
- **Interactive Canvas (`sketch` AnchorPane)**: Drag-and-drop elements layout.
- **Toolkit Menu**: Grouped lists of PNG face features (Hair, eyebrows, head shape, nose, eyes, lips, beard/mustache, and extra accessories).
- **Controls**: "Save Sketch" (writes canvas to PNG in `saved_sketches/`), "Reset Canvas", and "Compare Suspect" (triggers the AWS Rekognition workflow).

### E. Result Card
A compact suspect identification profile showing:
- Suspect's Name, Crime type, and City of registration (parsed from AWS `externalImageId`).
- Matching confidence rating (e.g. `98.54% Similarity Match`).
- ORIGINAL suspect mugshot retrieved directly from S3 bucket storage.
