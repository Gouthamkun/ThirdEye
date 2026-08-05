# Contributing to ThirdEye

Thank you for your interest in contributing to ThirdEye! We welcome contributions that improve the quality, documentation, performance, and functionality of this application.

## How Can I Contribute?

### Reporting Bugs
If you find a bug, please open a GitHub issue with:
- A clear description of the bug.
- Steps to reproduce the bug.
- Expected vs actual behavior.
- Screenshots or log outputs if applicable.

### Requesting Features
Suggest enhancements or new features by opening a feature request issue. Explain why the feature is valuable and how it should work.

### Submitting Pull Requests
1. **Fork** the repository and create your branch from `main`.
2. **Implement** your changes. Ensure code style is consistent with the codebase.
3. **Document** your changes: add JavaDocs, update design markdown files in `docs/` if modifying design.
4. **Test** your changes using Maven commands (`mvn clean test` and `mvn clean compile`).
5. **Submit** the PR with a detailed description of what it changes.

## Code Style & Standards

- **Formatting**: Follow standard Java coding conventions. Use spaces (not tabs) for indentation.
- **JavaDocs**: Add descriptive JavaDoc comments to all new public/protected classes, interfaces, and methods.
- **Logging**: Use standard Java logging API (`java.util.logging`) instead of raw `System.out.println` for application execution logs where possible.
- **Security**: Do not commit private API keys, configuration files, or database backups to git.

## Code of Conduct
Please note that this project is released with a Contributor Code of Conduct. By participating in this project, you agree to abide by its terms. See [CODE_OF_CONDUCT.md](CODE_OF_CONDUCT.md).
