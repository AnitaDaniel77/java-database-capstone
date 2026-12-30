package com.project.back_end.models; // lives in the models package

import jakarta.persistence.Entity; // marks the class as a table
import jakarta.persistence.GeneratedValue; // lets the database create the id
import jakarta.persistence.GenerationType; // the id strategy options
import jakarta.persistence.Id; // marks the primary key
import jakarta.persistence.ManyToOne; // many appointments link to one doctor or patient
import jakarta.persistence.Transient; // not saved as a column
import jakarta.validation.constraints.Future; // must be later than now
import jakarta.validation.constraints.NotNull; // field must have a value
import java.time.LocalDate; // date only
import java.time.LocalDateTime; // date and time
import java.time.LocalTime; // time only

@Entity // this class becomes the appointment table
public class Appointment { // a booking between a doctor and a patient

    @Id // primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // MySQL AUTO_INCREMENT
    private Long id; // unique appointment number

    @ManyToOne // adds a doctor_id foreign key column
    @NotNull(message = "doctor cannot be null") // every booking needs a doctor
    private Doctor doctor; // the doctor seeing the patient

    @ManyToOne // adds a patient_id foreign key column
    @NotNull(message = "patient cannot be null") // every booking needs a patient
    private Patient patient; // the patient being seen

    @NotNull(message = "appointment time cannot be null") // a time is required
    @Future(message = "Appointment time must be in the future") // no booking in the past
    private LocalDateTime appointmentTime; // start date and time

    @NotNull(message = "status cannot be null") // status is required
    private int status; // 0 = Scheduled, 1 = Completed

    public Appointment() { // empty constructor JPA needs
    }

    @Transient // worked out in code, never stored
    public LocalDateTime getEndTime() { // when the appointment finishes
        return appointmentTime.plusHours(1); // every booking lasts one hour
    }

    @Transient // worked out in code, never stored
    public LocalDate getAppointmentDate() { // just the day
        return appointmentTime.toLocalDate(); // drops the time part
    }

    @Transient // worked out in code, never stored
    public LocalTime getAppointmentTimeOnly() { // just the clock time
        return appointmentTime.toLocalTime(); // drops the date part
    }

    public Long getId() { // read the id
        return id; // give back the id
    }

    public void setId(Long id) { // change the id
        this.id = id; // store the new id
    }

    public Doctor getDoctor() { // read the doctor
        return doctor; // give back the doctor
    }

    public void setDoctor(Doctor doctor) { // change the doctor
        this.doctor = doctor; // store the new doctor
    }

    public Patient getPatient() { // read the patient
        return patient; // give back the patient
    }

    public void setPatient(Patient patient) { // change the patient
        this.patient = patient; // store the new patient
    }

    public LocalDateTime getAppointmentTime() { // read the start time
        return appointmentTime; // give back the start time
    }

    public void setAppointmentTime(LocalDateTime appointmentTime) { // change the start time
        this.appointmentTime = appointmentTime; // store the new start time
    }

    public int getStatus() { // read the status
        return status; // give back the status
    }

    public void setStatus(int status) { // change the status
        this.status = status; // store the new status
    }
}