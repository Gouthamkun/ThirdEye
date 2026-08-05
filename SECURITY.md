# Security Policy

## Supported Versions

Only the latest stable version of ThirdEye is currently supported for security updates.

| Version | Supported          |
| ------- | ------------------ |
| 1.0.x   | :white_check_mark: |
| < 1.0   | :x:                |

## Reporting a Vulnerability

We take the security of ThirdEye seriously. If you find a security vulnerability, please do NOT report it via public GitHub issues. Instead, follow these steps:

1. Draft a detailed explanation of the vulnerability, including step-by-step instructions to reproduce it.
2. Email your report to the project maintainers.
3. We will acknowledge receipt of your email within 48 hours and work with you to analyze and patch the vulnerability before public disclosure.

### Critical Warning: Hardcoded Credentials

> [!CAUTION]
> Avoid committing or publishing any AWS credentials (`aws_access_key_id` or `aws_secret_access_key`) or email app passwords in the repository. ThirdEye is designed to look up credentials using `DefaultCredentialsProvider`, which retrieves them from environment variables or local AWS configuration files (`~/.aws/credentials`). Please keep all secrets externalized.
