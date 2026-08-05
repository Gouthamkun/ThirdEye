# Release Notes - ThirdEye v1.0.0

We are proud to announce the initial release of **ThirdEye v1.0.0**, an AI-powered Criminal Face Recognition System that automates suspect identification workflows using cloud-based biometrics.

---

## Key Features

1. **Interactive Composite Sketch Board**:
   - Operator drawing interface to drag-and-drop pre-rendered face shapes, hair, eyes, eyebrows, nose, lips, and facial hair features.
   - Saves composited suspect designs to local PNG formats in `saved_sketches/`.

2. **AWS Rekognition Vector Matching Pipeline**:
   - Integrated search system querying face vector databases via the AWS Rekognition collection API.
   - Strict client-side similarity filter requiring match ratings of `90%` or higher.
   - Automated S3 suspect mugshot retrieval.

3. **Secure Workstation Authentication**:
   - Local administrative operator credentials check via SQLite database.
   - Client workstation hardware audit logging (IP and MAC address checks).
   - Dynamic SMTP two-factor authentication (OTP verification code).

4. **Production-Ready Maven Layout**:
   - Standard, clean Maven project layout promoting easy packaging and deployment.
   - Automated compilation and check pipelines via GitHub Actions CI.

---

## Known Limitations

- **Internet Connectivity Requirement**: The face-matching pipeline depends on AWS API endpoints. A lack of stable internet connectivity blocks suspect search operations.
- **Gmail Account Security**: SMTP email dispatch utilizes Google's standard mail servers and requires a pre-configured App Password.

---

## Future Roadmap

- **Offline Mode**: Integrate local deep face feature matching engines (such as OpenFace/DeepFace) for completely network-isolated operations.
- **Advanced Sketch Synthesis**: Leverage Generative Adversarial Networks (GANs) to automatically transform hand-drawn police sketches into photorealistic suspect portraits.
- **Case Management Database**: Expand the local SQLite schema to support multi-table logging of ongoing suspect profiles, active cases, and operator shift notes.
