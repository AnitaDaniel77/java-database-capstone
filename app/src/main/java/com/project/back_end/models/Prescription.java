package com.project.back_end.models; // lives in the models package

import jakarta.validation.constraints.NotNull; // field must have a value
import jakarta.validation.constraints.Size; // length limits
import org.springframework.data.annotation.Id; // MongoDB's _id field
import org.springframework.data.mongodb.core.mapping.Document; // marks a MongoDB document

@Document(collection = "prescriptions") // saved in the prescriptions collection
public class Prescription { // medicine given during an appointment

    @Id // MongoDB creates this ObjectId
    private String id; // text id, not a number

    @NotNull(message = "patient name cannot be null") // name is required
    @Size(min = 3, max = 100, message = "patient name must be 3 to 100 characters") // sensible name length
    private String patientName; // copied in for quick reading

    @NotNull(message = "appointment id cannot be null") // must belong to an appointment
    private Long appointmentId; // the MySQL appointment id

    @NotNull(message = "medication cannot be null") // medicine is required
    @Size(min = 3, max = 100, message = "medication must be 3 to 100 characters") // sensible name length
    private String medication; // name of the medicine

    @NotNull(message = "dosage cannot be null") // dosage is required
    @Size(min = 3, max = 20, message = "dosage must be 3 to 20 characters") // like "500mg"
    private String dosage; // how much to take

    @Size(max = 200, message = "doctor notes must be at most 200 characters") // optional but capped
    private String doctorNotes; // extra instructions

    public Prescription() { // empty constructor Spring Data needs
    }

    public Prescription(String patientName, Long appointmentId, String medication, String dosage, String doctorNotes) { // quick way to build one
        this.patientName = patientName; // store the patient name
        this.appointmentId = appointmentId; // store the appointment link
        this.medication = medication; // store the medicine
        this.dosage = dosage; // store the dosage
        this.doctorNotes = doctorNotes; // store the notes
    }

    public String getId() { // read the id
        return id; // give back the id
    }

    public void setId(String id) { // change the id
        this.id = id; // store the new id
    }

    public String getPatientName() { // read the patient name
        return patientName; // give back the patient name
    }

    public void setPatientName(String patientName) { // change the patient name
        this.patientName = patientName; // store the new patient name
    }

    public Long getAppointmentId() { // read the appointment id
        return appointmentId; // give back the appointment id
    }

    public void setAppointmentId(Long appointmentId) { // change the appointment id
        this.appointmentId = appointmentId; // store the new appointment id
    }

    public String getMedication() { // read the medicine
        return medication; // give back the medicine
    }

    public void setMedication(String medication) { // change the medicine
        this.medication = medication; // store the new medicine
    }

    public String getDosage() { // read the dosage
        return dosage; // give back the dosage
    }

    public void setDosage(String dosage) { // change the dosage
        this.dosage = dosage; // store the new dosage
    }

    public String getDoctorNotes() { // read the notes
        return doctorNotes; // give back the notes
    }

    public void setDoctorNotes(String doctorNotes) { // change the notes
        this.doctorNotes = doctorNotes; // store the new notes
    }
}