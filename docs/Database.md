# Database Design - ThirdEye

ThirdEye uses a localized SQLite database for administrative auditing, session logs, and operator authorization.

---

## Database Configuration

The SQLite database file is located at `database/login.sqlite`. The database connections are initialized through:
- `connectdb.java`: Static JDBC helper.
- `Login_screenController.java`: Verification queries during the operator login phase.

---

## Schema Design: `login_data` Table

The database has a single table `login_data` that manages administrative operators and audits the hardware identifiers of the workstations they connect from.

| Column | Data Type | Key Type | Description |
| --- | --- | --- | --- |
| **email** | TEXT | PRIMARY KEY | Unique email identifier for the administrative user. |
| **password** | TEXT | - | Hashed/plain administrative password. |
| **mac** | BLOB (TEXT) | - | MAC address of the authorized operator workstation. |
| **ip** | BLOB (TEXT) | - | Local IP address of the authorized operator workstation. |

---

## Database Audit Flow

```mermaid
graph TD
    Start([Operator Clicks Login]) --> DBConn[Establish Database Connection]
    DBConn --> QueryAdmin[Query login_data by Email & Password]
    QueryAdmin --> CheckUser{Admin Registered?}
    
    CheckUser -->|No| Reject([Reject Authentication])
    
    CheckUser -->|Yes| FetchHardware[Query Local Network Interface]
    FetchHardware --> GetIP[Retrieve IP: InetAddress.getLocalHost]
    FetchHardware --> GetMAC[Retrieve MAC Address Bytes]
    
    GetIP --> AuditCheck{Match IP/MAC in login_data?}
    GetMAC --> AuditCheck
    
    AuditCheck -->|Match| ProceedOTP[Proceed to OTP Send Stage]
    AuditCheck -->|Mismatch| LogWarning[Display Audit Info Warning & Allow OTP]
```

## Administration and Management

To inspect the SQLite database, run the `analyze_db.py` script:

```bash
python database/analyze_db.py
```

This script connects to `database/login.sqlite`, retrieves the list of active tables, checks column definitions, and prints existing entries.
