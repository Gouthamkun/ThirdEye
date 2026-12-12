# Contributions to ThirdEye

## Overview

Contributed to the backend development and cloud integration of **ThirdEye – AI-Powered Criminal Face Recognition System**. The primary responsibilities include AWS cloud integration, dataset management, facial indexing, search result processing, image retrieval, and backend-frontend integration.

## Key Contributions

### Contribution 1: AWS Cloud Integration

**Source File:** `AwsConfig.java`

Integrated the Java application with AWS S3 and AWS Rekognition using the AWS SDK for Java.

- Configured AWS service clients for cloud storage and facial recognition operations.
- Managed AWS region configuration, credential providers, and HTTP client configuration.
- Established communication between the Java application and AWS services.
- Implemented centralized AWS configuration to improve code reusability and maintainability.

**Technical Skills Demonstrated:** Java, AWS SDK, cloud computing, API integration, HTTP communication, and Builder Design Pattern.

### Contribution 2: Dataset Management and Facial Indexing

**Source File:** `DatabasePopulator.java`

Developed the dataset population module to integrate reference photograph storage with AWS Rekognition facial indexing.

- Managed reference photograph filenames using Java arrays and enhanced for loops.
- Implemented local file validation before uploading photographs.
- Integrated the AWS S3 `putObject()` API to upload reference photographs to cloud storage.
- Utilized the AWS Rekognition `indexFaces()` API to index facial feature representations.
- Assigned external image IDs to establish a logical relationship between stored photographs and indexed facial records.
- Implemented API response validation and exception handling.

**Technical Skills Demonstrated:** Java file handling, arrays, cloud storage, dataset management, API integration, and AI service integration.

### Contribution 3: Face-Search and Result-Processing Logic

**Source File:** `FaceMatcher.java`

Implemented backend logic for communicating with AWS Rekognition and processing facial search results.

- Utilized Java NIO to read input images and convert them into byte arrays.
- Used `SdkBytes` to represent binary image data in an AWS SDK-compatible format.
- Constructed API request objects using the Builder Design Pattern.
- Integrated the AWS Rekognition `searchFacesByImage()` API to retrieve potential facial matches.
- Implemented application-level result processing using Java Collections, enhanced for loops, and conditional statements.
- Applied a configured similarity threshold of 90% to qualify potential matches.
- Implemented null checks, empty-response validation, and exception handling.
- Organized processed result information into a structured Java model object.

The configured similarity threshold represents an application-level filtering condition and does not indicate verified identification accuracy.

**Technical Skills Demonstrated:** Java NIO, Collections Framework, binary data processing, API response handling, conditional logic, linear traversal, and exception handling.

### Contribution 4: Retrieving the Matching Photograph

**Source File:** `S3ImageFetcher.java`

Implemented functionality to retrieve the corresponding reference photograph from AWS S3.

- Utilized external image IDs to associate facial search results with stored photographs.
- Implemented Java string manipulation to construct the corresponding S3 object keys.
- Integrated the AWS S3 `getObjectAsBytes()` API for image retrieval.
- Processed retrieved photographs as byte arrays without requiring additional local image files.
- Implemented exception handling to manage unsuccessful image retrieval operations.

**Technical Skills Demonstrated:** AWS S3, object retrieval, API integration, string manipulation, byte-array handling, and exception handling.

### Contribution 5: Backend and Frontend Integration

**Source Files:** `MatchResult.java` and `ResultController.java`

Integrated the backend result-processing module with the JavaFX user interface.

- Implemented a structured `MatchResult` model class to encapsulate processed result information.
- Applied object-oriented programming principles to maintain separation between backend logic and frontend presentation.
- Utilized `ByteArrayInputStream` to convert retrieved image bytes into JavaFX-compatible image objects.
- Integrated JavaFX UI components to display available record metadata, similarity scores, and reference photographs.
- Implemented validation to handle unavailable result information and image data.

**Technical Skills Demonstrated:** Object-oriented programming, data encapsulation, Data Transfer Object (DTO) pattern, Java I/O streams, JavaFX, and frontend-backend integration.

## Technologies Used

- **Programming Language:** Java
- **Frontend Framework:** JavaFX
- **Cloud Platform:** Amazon Web Services (AWS)
- **Cloud Storage:** AWS S3
- **AI Service:** AWS Rekognition
- **SDK:** AWS SDK for Java
- **Build Automation:** Apache Maven
- **Communication Protocol:** HTTPS
- **Design Patterns:** Builder Design Pattern and Data Transfer Object (DTO)

## Contribution Summary

These contributions focused on developing and integrating the backend components of ThirdEye, establishing communication with AWS cloud services, managing reference image data, processing API responses, and connecting backend results with the JavaFX interface.

The implementation emphasizes modular programming, code reusability, structured data handling, exception management, and separation of concerns.

## Responsible Usage

ThirdEye is intended to assist forensic investigations by presenting potential facial matches. Facial similarity scores should not be treated as confirmed identity verification. All potential matches require independent human verification.

## Code of Conduct
Please note that this project is released with a Contributor Code of Conduct. By participating in this project, you agree to abide by its terms. See [CODE_OF_CONDUCT.md](CODE_OF_CONDUCT.md).
