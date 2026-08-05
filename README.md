# ThirdEye - AI-Powered Criminal Face Recognition System

<div align="center">
  <img src="src/main/resources/thirdeye/v2/Transparent%20Logo.png" alt="ThirdEye Logo" width="180">
  <p><strong>Advanced Biometric Sketch Matching & Forensic Law Enforcement Portal</strong></p>
</div>

---

<div align="center">

[![Java Version](https://img.shields.io/badge/Java-1.8%20%2F%2011%20%2F%2017-orange.svg?style=flat-square&logo=java)](https://www.oracle.com/java/)
[![Maven Build](https://img.shields.io/badge/Maven-3.9.x-blue.svg?style=flat-square&logo=apache-maven)](https://maven.apache.org/)
[![License](https://img.shields.io/badge/License-MIT-green.svg?style=flat-square)](LICENSE)
[![GitHub stars](https://img.shields.io/github/stars/Gouthamkun/ThirdEye.svg?style=flat-square&label=Stars&color=yellow)](https://github.com/Gouthamkun/ThirdEye/stargazers)
[![GitHub forks](https://img.shields.io/github/forks/Gouthamkun/ThirdEye.svg?style=flat-square&label=Forks&color=blue)](https://github.com/Gouthamkun/ThirdEye/network/members)
[![Repo Size](https://img.shields.io/github/repo-size/Gouthamkun/ThirdEye.svg?style=flat-square&label=Repo%20Size&color=brightgreen)](https://github.com/Gouthamkun/ThirdEye)
[![Language](https://img.shields.io/github/languages/top/Gouthamkun/ThirdEye.svg?style=flat-square&color=purple)](https://github.com/Gouthamkun/ThirdEye)

</div>

---

## 📖 Project Overview

**ThirdEye** is a production-grade, AI-driven forensic face recognition platform designed for law enforcement agencies, suspect identification divisions, and security analysts. The application streamlines the investigative pipeline by allowing forensic artists to composite suspect sketches on an interactive canvas or upload pre-existing composite drawings, which are then analyzed against real criminal databases using deep neural models.

### Real-World Motivation
Forensic art remains a vital component of suspect identification when photographic evidence is missing. However, traditional workflows require manually comparing face composites against thousands of mugshots. ThirdEye automates this process using highly scalable cloud biometrics, narrowing down matching suspects in seconds and generating confidence metrics.

### Problem Statement
How can investigators match digital face sketches containing high variance and non-photorealistic details against cataloged, high-resolution offender photographs without executing manual searches?

### Objectives
* **Interactive Compositing**: Enable rapid sketch assembly using pre-rendered face elements.
* **Vector Face Matching**: Query composite sketches directly against criminal image databases.
* **Workstation Auditing**: Secure administrative operator authentication using local SQLite hardware checks and SMTP two-factor OTP generation.
* **Scalable Infrastructure**: Rely on high-performance AWS cloud vision APIs to perform real-time biometrics processing.

---

## 🛠️ Technology Stack

ThirdEye is engineered with a split architecture: a lightweight desktop client handling UI compositing, local access audits, and a scalable cloud core executing image processing.

| Component | Technology | Why Chosen? |
| --- | --- | --- |
| **Core Runtime** | Java Development Kit | Offers platform independence, thread safety, and robust desktop processing performance. |
| **GUI Framework** | JavaFX + SceneBuilder | Supports advanced layouts, drag-and-drop actions, canvas rendering, and custom CSS styling. |
| **Build System** | Apache Maven | Simplifies dependency management, build processes, and CI/CD pipelines. |
| **AI Matching** | AWS Rekognition | Provides deep-learning face analysis, feature extraction, and sub-second matching. |
| **Cloud Storage** | AWS S3 | Secure, highly available object storage to host mugshot databases and sketches. |
| **Database** | SQLite + JDBC | Lightweight local database needing zero server configuration, ideal for audits. |

---

## 📐 System Architecture & Diagrams

ThirdEye integrates a localized administrative client with AWS cognitive cloud services.

### Overall System Architecture
```mermaid
graph TD
    UI[JavaFX UI Desktop App] -->|Operator Audit| LocalDB[(SQLite Local DB)]
    UI -->|SMTP Protocol| Email[Google Mail Server]
    UI -->|Image Snapshot| S3[AWS S3 Bucket]
    UI -->|Trigger Match| Rekognition[AWS Rekognition Service]
    Rekognition -.->|Index Comparison| S3
```

Detailed design diagrams are available in the documentation:
* **Runtime Sequence Flows**: See [docs/SystemDesign.md](docs/SystemDesign.md)
* **AWS Integration Workflows**: See [docs/AWS_Setup.md](docs/AWS_Setup.md)
* **Face Recognition Pipelines**: See [docs/FaceRecognition.md](docs/FaceRecognition.md)
* **Database Logs Audit Flow**: See [docs/Database.md](docs/Database.md)

---

## 📂 Repository Structure

The project has been cleaned, separating the compiled artifacts, manual libraries, and local build outputs into a structured open-source repository format:

```text
ThirdEye/
├── .github/workflows/          # GitHub CI/CD build scripts
│   └── maven-build.yml
├── assets/                     # Graphic assets and design resources
│   └── design/
│       └── element softcopy.psd
├── database/                   # Administrative database config and scripts
│   ├── login.sqlite            # Pre-configured SQLite file
│   └── analyze_db.py           # Database inspector script
├── docs/                       # In-depth engineering documentation
│   ├── Architecture.md
│   ├── SystemDesign.md
│   ├── Installation.md
│   ├── Deployment.md
│   ├── AWS_Setup.md
│   ├── Database.md
│   ├── JavaFX_UI.md
│   ├── FaceRecognition.md
│   ├── DeveloperGuide.md
│   └── Troubleshooting.md
├── src/                        # Main JavaFX application code and resources
│   ├── main/
│   │   ├── java/               # Java package layers
│   │   └── resources/          # FXML layouts, CSS styling, UI icon parts
├── pom.xml                     # Maven project configuration file
├── LICENSE                     # MIT license agreement
├── .gitignore                  # Git patterns configuration
├── README.md                   # Project overview
├── CONTRIBUTING.md             # Contributor workflows guide
├── CHANGELOG.md                # Release versions tracker
├── CODE_OF_CONDUCT.md          # Team rules and covenant
└── SECURITY.md                 # Security vulnerability protocols
```

---

## 🚀 Installation & Setup

For quick installation, configure your AWS local credentials and compile:

1. **Clone the Repository**:
   ```bash
   git clone https://github.com/Gouthamkun/ThirdEye.git
   cd ThirdEye
   ```

2. **Configure AWS Credentials**:
   ```bash
   aws configure
   ```

3. **Verify Database Connection**:
   ```bash
   python database/analyze_db.py
   ```

4. **Compile and Run**:
   ```bash
   mvn clean compile
   mvn javafx:run
   ```

*For complete guides on configurations, troubleshooting, and bucket creation, read the [docs/Installation.md](docs/Installation.md) guide.*

---

## 🔮 Future Enhancements

* **Real-time Video Matching**: Connect live RTSP security streams to matching collections.
* **On-Premise AI Models**: Integrate OpenFace/DeepFace neural network engines for off-line matching.
* **Criminal Profiling**: Expand SQLite tables to store detailed criminal case records locally.

---

## 👥 Authors & Acknowledgements

* **Akash Sahu** - *Initial Work & Architecture*
* **Goutham Kundeti** - *Lead Maintainer & Repository Administrator*

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.
