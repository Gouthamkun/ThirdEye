# Installation Guide - ThirdEye

This guide provides instructions to download, configure, compile, and run ThirdEye on a local workstation.

---

## Prerequisites

Before starting, ensure that the following tools are installed:

1. **Java Development Kit (JDK)**: JDK 8 or JDK 17 (the project uses Java 8 source/target compatibility, but requires a JDK supporting JavaFX 17 runtime, such as BellSoft Liberica JDK or Azul Zulu OpenJDK with JavaFX packaged, or any standard JDK with Maven fetching dependencies).
2. **Apache Maven**: Version 3.8.x or 3.9.x.
3. **AWS CLI**: Installed and configured with permissions for S3 and Rekognition.
4. **Python** (Optional): Version 3.x (to run database diagnostic scripts).

---

## Step 1: Clone the Repository

Download the repository code to your local machine:

```bash
git clone https://github.com/Gouthamkun/ThirdEye.git
cd ThirdEye
```

---

## Step 2: Configure AWS CLI

ThirdEye integrates with AWS S3 and AWS Rekognition. You must configure your local AWS profile credentials:

1. Run the AWS config command:
   ```bash
   aws configure
   ```
2. Enter your credentials when prompted:
   - **AWS Access Key ID**: Your IAM user access key.
   - **AWS Secret Access Key**: Your IAM user secret access key.
   - **Default region name**: `us-east-1` (or whichever region matches your `AwsConfig.java` settings).
   - **Default output format**: `json`

Ensure your IAM user has the following policies attached:
- `AmazonS3FullAccess`
- `AmazonRekognitionFullAccess`

---

## Step 3: Configure SQLite Database

The SQLite database file `login.sqlite` is already initialized and located under the `database/` folder of the repository.

To verify your local database structure, you can run the provided Python script:

```bash
python database/analyze_db.py
```

Expected output:
```text
Tables: ['login_data']
Structure of login_data:
  email (TEXT)
  password (TEXT)
  mac (BLOB)
  ip (BLOB)
```

---

## Step 4: Compile and Package the Project

Build the project using Maven to compile source files and download the necessary dependencies:

```bash
mvn clean compile
```

To package the project into a distributable JAR file:

```bash
mvn clean package
```

---

## Step 5: Run the Application

Start the JavaFX application directly using the Maven JavaFX plugin:

```bash
mvn javafx:run
```

Once started, the application will display the undecorated splash screen for 5 seconds before opening the Login window.
