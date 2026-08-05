# Deployment Guide - ThirdEye

This document outlines the deployment topology, environment distribution, packaging, and execution procedures for deploying ThirdEye.

---

## Deployment Architecture

ThirdEye is deployed as a thick desktop client application on operators' workstations. The client maintains a local SQLite database file for administrative auditing and relies on external secure internet communication to query AWS S3 and AWS Rekognition APIs.

```mermaid
deployment
    node Workstation ["Operator Desktop Workstation"] {
        artifact JAR ["ThirdEyeV2-1.0-SNAPSHOT.jar"]
        database DB ["Local SQLite File (database/login.sqlite)"]
        node JVM ["Java Runtime Environment (JRE)"]
    }
    
    node AWSCloud ["AWS Cloud Infrastructure"] {
        node S3Bucket ["AWS S3 Storage"] {
            artifact Mugshots ["Suspect Photos (database/)"]
            artifact Sketches ["Uploaded Queries (sketches/)"]
        }
        node Rekognition ["AWS Rekognition Service"] {
            artifact Collection ["Face Vector Database"]
        }
    }
    
    JAR --> JVM : Runs inside
    JAR -->|Reads/Writes| DB : JDBC SQLite connection
    JAR -->|HTTPS REST API (port 443)| S3Bucket : Uploads/Downloads image bytes
    JAR -->|HTTPS REST API (port 443)| Rekognition : Sends face vectors for match query
```

---

## Packaging the Application

To build a standalone executable artifact for operator distribution:

1. **Standard Maven Package**:
   ```bash
   mvn clean package
   ```
   This generates a compiled `ThirdEyeV2-1.0-SNAPSHOT.jar` inside the `target/` directory.

2. **Distribution Checklist**:
   To distribute the application to a new operator machine, bundle the following files:
   ```text
   ThirdEye-Release/
   ├── ThirdEyeV2-1.0-SNAPSHOT.jar
   ├── database/
   │   └── login.sqlite
   └── assets/
       └── design/
           └── element softcopy.psd
   ```

3. **Running the Packaged JAR**:
   Run the application from the directory containing the `database/` folder using:
   ```bash
   java -jar target/ThirdEyeV2-1.0-SNAPSHOT.jar
   ```

   *Note: Ensure the target system has Java installed and that AWS credentials are set up on the operator's workspace.*
