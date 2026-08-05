# Troubleshooting Guide - ThirdEye

This guide addresses common errors encountered during local deployment, AWS integration, database connections, and SMTP email services.

---

## 1. Database Connection Failures
* **Symptom**: `JavaConnect : [SQLITE_ERROR] database is locked` or `no such table: login_data`.
* **Fix**:
  1. Ensure that the database folder is located in the working directory of the application: `database/login.sqlite`.
  2. Verify that no other process is holding a lock on the `login.sqlite` file (e.g. an open session in a database browser).
  3. Run the database check script to confirm table structures:
     ```bash
     python database/analyze_db.py
     ```

---

## 2. AWS Rekognition or S3 Errors
* **Symptom**: `software.amazon.awssdk.services.rekognition.model.RekognitionException: The Access Key Id or Secret Access Key is invalid` or `Access Denied`.
* **Fix**:
  1. Verify your local AWS configuration profiles by checking `~/.aws/credentials` or running `aws configure list`.
  2. Verify that the credentials have full permissions for the target bucket (`thirdeye-face-bucket-us-372666940264-us-east-1-an`) and collection (`thirdeye-collection`).
  3. Ensure your local clock is synchronized. AWS APIs reject requests with signature timestamps mismatching AWS server time.

---

## 3. SMTP OTP Email Delivery Errors
* **Symptom**: `Please check your internet connection` error popup or `AuthenticationFailedException` in the terminal logs.
* **Fix**:
  1. ThirdEye SMTP service routes emails through `smtp.gmail.com` on port `587`. Ensure your workstation firewall or network policy does not block outbound traffic on port `587`.
  2. Check that the sender email and credentials match. If using Gmail, you cannot use your standard account password; you must create and supply an **App Password** under Google Account security settings.
  3. Double check the sender address coordinates:
     ```java
     transport.connect("smtp.gmail.com", "YOUR_EMAIL@gmail.com", "YOUR_APP_PASSWORD");
     ```

---

## 4. JavaFX Runtime and Compilation Errors
* **Symptom**: `java.lang.UnsupportedClassVersionError: org/openjfx/javafx-controls has been compiled by a more recent version of the Java Runtime`.
* **Fix**:
  1. The JavaFX version configured in `pom.xml` is `17`, which requires JDK 11 or later.
  2. Ensure that your IDE or terminal Maven runner is configured to use JDK 11, 17, or 21. Check your configuration using `mvn -version`.
