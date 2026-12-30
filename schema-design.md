# Smart Clinic Schema Design

The Smart Clinic uses two databases. MySQL holds the structured core data (patients, doctors, appointments, admins), where every record has the same shape and the links between records must stay correct. MongoDB holds prescriptions and messages, where the shape changes from one record to the next and nested data fits better in a document.

## MySQL Database Design

### Table: patients
- id: INT, Primary Key, AUTO_INCREMENT
- name: VARCHAR(100), NOT NULL
- email: VARCHAR(100), NOT NULL, UNIQUE
- password: VARCHAR(255), NOT NULL
- phone: VARCHAR(10), NOT NULL
- address: VARCHAR(255), NOT NULL
- date_of_birth: DATE, NULL

Note: email is UNIQUE because a patient signs up and logs in with it. The password column stores a hash, never plain text, which is why it's 255 long. Email and phone formats are validated in Java code before saving.

Note: a patient with appointments can't be deleted (the appointments foreign key uses ON DELETE RESTRICT). Medical history must be kept, so a patient who leaves keeps their old appointments on record.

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
- patient_id: INT, NOT NULL, Foreign Key → patients(id) ON DELETE RESTRICT
- appointment_time: DATETIME, NOT NULL
- status: INT, NOT NULL, DEFAULT 0 (0 = Scheduled, 1 = Completed, 2 = Cancelled)
- UNIQUE (doctor_id, appointment_time)

Note: every appointment lasts one hour, so only the start time is stored and the end time is worked out in code. The UNIQUE pair blocks two bookings at the same start time, and the booking service also checks for overlapping hours, so a doctor never has overlapping appointments.

Note: past appointments are kept, not deleted. Cancelled ones are marked status 2 instead of being removed, so the history stays for patient records and the monthly report.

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

Note: each doctor has their own time slots. Patients are offered the doctor's working hours minus any blocked periods in this table and any slots already booked. When a doctor is deleted, their blocks are deleted too, because they mean nothing without the doctor.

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

Note: every prescription is tied to one appointment through appointmentId, because a doctor writes it during a consultation. It stores only the MySQL ids, not the full patient object, so a patient's details live in one place and never go out of date. patientName is copied in on purpose so a doctor can read the prescription quickly.

Note: the medications array holds as many medicines as the visit needs, which would take an extra table and a join in MySQL. If new fields are needed later (for example allergyWarnings), new documents can include them without changing the old ones.

### Collection: messages

```json
{
  "_id": "ObjectId('64abc789012')",
  "appointmentId": 51,
  "senderRole": "patient",
  "senderId": 12,
  "receiverRole": "doctor",
  "receiverId": 3,
  "text": "Can I take the Paracetamol with food?",
  "sentAt": "2026-12-23T08:15:00Z",
  "read": false,
  "attachments": []
}
```

Note: one document per chat message, linked to the appointment it's about. The attachments array stays empty unless a file is sent, which is the kind of optional data that suits MongoDB.