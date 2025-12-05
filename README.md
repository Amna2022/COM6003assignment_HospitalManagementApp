#  Care Connect – Hospital Management App  
A secure, lightweight, and easy-to-use Android mobile application designed to help hospital staff manage patients, record vital signs, and organise appointments.

---


#   Overview
Care Connect is an Android-based hospital management system developed for the  
**COM6003 – Secure Development and Deployment** module 

The app includes:
- Patient registration  
- EHR viewing  
- Vital signs recording  
- Appointment booking  
- Secure admin login  
- Biometric authentication  
- Room database for safe data handling  

The goal was to build a clean and functional app while applying secure coding practices.

---

#   Main Features

###  Patient Management
- Register new patients  
- View list of registered patients  
- Open Electronic Health Records (EHR)

###  Vital Signs Recording
- Add temperature  
- Add heart rate  
- Add blood pressure  
- View patient’s reading history  

###  Secure Authentication
- Admin login  
- SharedPreferences session handling  
- Biometric login (fingerprint)  
- Logout functionality  

###  Appointment Management
- Add appointment date, time, and notes  
- Stored locally using Room  

###  Future Sensor Integration
- Placeholder button for scanning patient cards  

---

#   Screenshots



Example:

!(screenshots/Screenshot_2025-12-04_200349.png)  
!(screenshots/Screenshot_2025-12-04_200404.png)  
!(screenshots/Screenshot_2025-12-04_203123.png)  
!(screenshots/Screenshot_2025-12-04_203240.png)
!(screenshots/Screenshot_2025-12-04_203314.png)
!(screenshots/Screenshot_2025-12-04_203647.png)
!(screenshots/Screenshot_2025-12-04_203423.png)
!(screenshots/Screenshot_2025-12-04_203518.png)
!(screenshots/Screenshot_2025-12-04_203559.png)
!(screenshots/Screenshot_2025-12-04_203614.png)



---

#   Technical Architecture

###  Language:  
Java

###  Framework / Tooling:  
Android Studio  
Room (ORM over SQLite)  
BiometricPrompt API  

###  Architecture Style:  
Activity-based + DAO pattern  

---

#   Database Structure (Room)

### **Patient Entity**
| Field | Type |
|-------|--------|
| id | int |
| name | String |
| nhsNumber | String |
| age | int |
| gender | String |

### **VitalSigns Entity**
| Field | Type |
|--------|--------|
| id | int |
| patientId | int |
| temperature | double |
| heartRate | int |
| bloodPressure | String |

### **Appointment Entity**
| Field | Type |
|--------|--------|
| id | int |
| date | String |
| time | String |
| notes | String |

---

#   Security Features

- Parameterised SQL queries  
- Biometric authentication (Fingerprint)  
- Secure SharedPreferences session handling  
- Input validation  
- Separation of concerns between Activities and DAO  

---

#   How to Install & Run

Clone the repo:
```
git clone https://github.com/Amna2022/COM6003assignment_HospitalManagementApp
```

Open in Android Studio:

1. File Open  
2. Select project folder  
3. Allow Gradle to sync  
4. Click Run  

To test fingerprint:
- Enable fingerprint in emulator settings  
- Register a test fingerprint  

---

#   Project Structure

```
app/
│
├── java/
│   ├── activities/
│   ├── data/
│   │   ├── dao/
│   │   └── entities/
│   └── AppDatabase.java
│
├── res/
│   ├── layout/
│   └── values/
│
└── AndroidManifest.xml
```

---

#   Future Improvements

- Encrypt patient data  
- Role-based access  
- Appointment editing  
- NFC or barcode patient card scanning  
- Cloud sync  
- Expanded EHR sections  

---

#   GitHub Repository

 **https://github.com/Amna2022/COM6003assignment_HospitalManagementApp**

---

#   AI Declaration

AI was used only to help understand Android concepts and organise explanations.  
All coding and implementation were completed by me.

---

#   Author

**Amna Ibrahim**  
Leeds Trinity University  
COM6003 – Secure Software Development  
