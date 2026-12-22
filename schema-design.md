# Smart Clinic Schema Design

The Smart Clinic uses two databases. MySQL holds the structured core data (patients, doctors, appointments, admins), where every record has the same shape and the links between records must stay correct. MongoDB holds prescriptions, where the shape changes from one visit to the next and nested data such as multiple medicines fits better in a document.

## MySQL Database Design

### Table: patients
- id: INT, Primary Key, AUTO_INCREMENT
- name: VARCHAR(100), NOT NULL
- email: VARCHAR(100), NOT NULL, UNIQUE
- password: VARCHAR(255), NOT NULL
- phone: VARCHAR(10), NOT NULL
- address: VARCHAR(255), NOT NULL
- date_of_birth: DATE, NULL

Note: email is UNIQUE because a patient signs up and logs in with it, so two accounts can't share one. The password column stores a hash, never plain text, which is why it's 255 long.

### Table: doctors
- id: INT, Primary Key, AUTO_INCREMENT
- name: VARCHAR(100), NOT NULL
- specialty: VARCHAR(50), NOT NULL
- email: VARCHAR(100), NOT NULL, UNIQUE
- password: VARCHAR(255), NOT NULL
- phone: VARCHAR(10), NOT NULL

Note: specialty is NOT NULL because patients search and filter doctors by it. The unique email stops the admin from adding the same doctor twice.

### Table: appointments
- id: INT, Primary Key, AUTO_INCREMENT
- doctor_id: INT, NOT NULL, Foreign Key → doctors(id)
- patient_id: INT, NOT NULL, Foreign Key → patients(id)
- appointment_time: DATETIME, NOT NULL
- status: INT, NOT NULL, DEFAULT 0 (0 = Scheduled, 1 = Completed, 2 = Cancelled)
- UNIQUE (doctor_id, appointment_time)

Note: every appointment lasts one hour, so only the start time is stored and the end time is worked out in code. The UNIQUE pair stops two patients booking the same doctor at the same time. Appointments are not deleted when a doctor is removed. They are marked Cancelled instead, so the history stays for the monthly report.

### Table: admin
- id: INT, Primary Key, AUTO_INCREMENT
- username: VARCHAR(50), NOT NULL, UNIQUE
- password: VARCHAR(255), NOT NULL

Note: admins log in with a username instead of an email, as in the admin login story.

### Table: doctor_unavailability
- id: INT, Primary Key, AUTO_INCREMENT
- doctor_id: INT, NOT NULL, Foreign Key → doctors(id) ON DELETE CASCADE
- start_time: DATETIME, NOT NULL
- end_time: DATETIME, NOT NULL
- CHECK (end_time > start_time)

Note: this table supports the doctor story "Mark unavailability". Blocked periods are hidden from patients when they pick a slot. When a doctor is deleted, their blocks are deleted too, because they mean nothing without the doctor.

### Stored procedure: appointments per month
The admin report story needs a stored procedure that counts appointments per month from the appointments table, grouped by year and month of appointment_time.

## MongoDB Collection Design

### Collection: prescriptions

```json
{
  "_id": "ObjectId('64abc123456')",
  "appointmentId": 51,
  "patientId": 12,
  "doctorId": 3,
  "patientName": "Thandi Mokoena",
  "issuedAt": "2026-12-22T10:30:00Z",
  "medications": [
    {
      "name": "Amoxicillin",
      "dosage": "500mg",
      "frequency": "3 times a day",
      "durationDays": 7
    },
    {
      "name": "Paracetamol",
      "dosage": "500mg",
      "frequency": "Every 6 hours when needed",
      "durationDays": 5
    }
  ],
  "doctorNotes": "Take Amoxicillin after meals. Come back if the fever lasts more than 3 days.",
  "refillCount": 1,
  "pharmacy": {
    "name": "Brakpan Central Pharmacy",
    "phone": "0115550123"
  },
  "tags": ["infection", "follow-up"]
}
```

Note: appointmentId, patientId and doctorId are the MySQL ids, so a prescription links back to its appointment without copying the whole patient record. patientName is copied in on purpose so a doctor can read the prescription quickly. The medications array holds as many medicines as the visit needs, which would take an extra table and a join in MySQL. pharmacy is a nested object because it's only ever read together with the prescription.