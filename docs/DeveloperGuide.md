# Developer Guide - ThirdEye

Welcome to the ThirdEye development team. This guide outlines package structures, coding standards, error handling models, and workflows to maintain consistency across the codebase.

---

## 1. Project Organization

The project directory structure is organized as follows:

- `src/main/java/thirdeye/v2/`: Core Java source code files and view controllers.
- `src/main/resources/thirdeye/v2/`: UI layouts (`.fxml`), styling (`.css`), and image assets.
- `database/`: Database SQLite schemas and analysis scripts.
- `assets/`: Design source files, guidelines, and documentation assets.
- `docs/`: In-depth system guides and architectural workflows.
- `.github/workflows/`: CI pipeline configurations.

---

## 2. Coding Standards

- **Class Names**: Use PascalCase (e.g. `FaceMatcher`, `AwsConfig`).
- **Method & Variable Names**: Use camelCase (e.g. `searchFace`, `imageBytes`).
- **Constants**: Use UPPER_SNAKE_CASE (e.g. `BUCKET_NAME`, `COLLECTION_ID`, `SMTP_PORT`).
- **Magic Numbers**: Avoid hardcoded numbers or strings in control layers. Declare static final constants instead.
- **JavaDocs**: Every class and public method must have a header comment:
  ```java
  /**
   * Short description of the method's purpose.
   * 
   * @param imagePath absolute file path of the suspect sketch.
   * @return MatchResult populated with suspect details, or null if not found.
   */
  ```

---

## 3. Exception Handling and Logging

1. **Graceful Degradation**: Do not allow a failed cloud network request to crash the desktop UI. Wrap S3 and Rekognition requests in `try-catch` blocks and return informative logs or UI alerts.
2. **JavaFX Thread Safety**: Never execute network operations (blocking calls) on the JavaFX main application thread. Always spawn background threads and wrap user interface updates in `Platform.runLater()`.
3. **Structured Logs**: Avoid using `e.printStackTrace()` or raw `System.out.println()` for production error messages. Use Java's native logging framework (`java.util.logging.Logger`) or SLF4J coordinates included in the dependencies.
