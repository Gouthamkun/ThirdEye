# Changelog

All notable changes to the ThirdEye project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.0.0] - 2026-08-05

### Added
- Created professional repository structure promoting the main JavaFX application to the project root.
- Added comprehensive system documentation in the `docs/` directory detailing AWS setup, database, architecture, and face recognition pipelines.
- Integrated GitHub Actions Maven workflow for automated building, compilation checks, and packaging.
- Added `.gitignore`, `LICENSE`, `SECURITY.md`, `CONTRIBUTING.md`, and `CODE_OF_CONDUCT.md` templates.

### Changed
- Relocated SQLite `login.sqlite` to `database/` and updated connection references in Java files (`connectdb.java`, `Login_screenController.java`) and Python helper utilities.
- Upgraded project logging, refactored magic numbers in controllers, and added thorough JavaDocs comments.

### Removed
- Removed the deprecated Swing sub-project `ThirdEye_FaceMatch` to keep repository focus clean.
- Removed redundant external JAR dependencies (`Java Libraies(Part 1)` and duplicate JARs in resource directories) to save repository space and rely strictly on Maven dependency management.
- Removed hardcoded AWS keys from resources to prevent security issues.
