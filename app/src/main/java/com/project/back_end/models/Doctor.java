package com.project.back_end.models; // lives in the models package

import com.fasterxml.jackson.annotation.JsonProperty; // controls how a field shows in JSON
import jakarta.persistence.ElementCollection; // stores a list in its own small table
import jakarta.persistence.Entity; // marks the class as a table
import jakarta.persistence.GeneratedValue; // lets the database create the id
import jakarta.persistence.GenerationType; // the id strategy options
import jakarta.persistence.Id; // marks the primary key
import jakarta.validation.constraints.Email; // must look like an email
import jakarta.validation.constraints.NotNull; // field must have a value
import jakarta.validation.constraints.Pattern; // must match a pattern
import jakarta.validation.constraints.Size; // length limits
import java.util.List; // the List type

@Entity // this class becomes the doctor table
public class Doctor { // a healthcare provider

    @Id // primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // MySQL AUTO_INCREMENT
    private Long id; // unique doctor number

    @NotNull(message = "name cannot be null") // name is required
    @Size(min = 3, max = 100, message = "name must be 3 to 100 characters") // sensible name length
    private String name; // full name

    @NotNull(message = "specialty cannot be null") // specialty is required
    @Size(min = 3, max = 50, message = "specialty must be 3 to 50 characters") // sensible specialty length
    private String specialty; // for example Cardiology

    @NotNull(message = "email cannot be null") // email is required
    @Email(message = "email must be valid") // checks the email format
    private String email; // login and contact email

    @NotNull(message = "password cannot be null") // password is required
    @Size(min = 6, message = "password must be at least 6 characters") // minimum length
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY) // never shown in responses
    private String password; // login password

    @NotNull(message = "phone cannot be null") // phone is required
    @Pattern(regexp = "\\d{10}", message = "Phone number must be 10 digits") // exactly 10 digits
    private String phone; // contact number

    @ElementCollection // saved in a separate doctor_available_times table
    private List<String> availableTimes; // slots like "09:00-10:00"

    public Doctor() { // empty constructor JPA needs
    }

    public Long getId() { // read the id
        return id; // give back the id
    }

    public void setId(Long id) { // change the id
        this.id = id; // store the new id
    }

    public String getName() { // read the name
        return name; // give back the name
    }

    public void setName(String name) { // change the name
        this.name = name; // store the new name
    }

    public String getSpecialty() { // read the specialty
        return specialty; // give back the specialty
    }

    public void setSpecialty(String specialty) { // change the specialty
        this.specialty = specialty; // store the new specialty
    }

    public String getEmail() { // read the email
        return email; // give back the email
    }

    public void setEmail(String email) { // change the email
        this.email = email; // store the new email
    }

    public String getPassword() { // read the password (inside the app only)
        return password; // give back the password
    }

    public void setPassword(String password) { // change the password
        this.password = password; // store the new password
    }

    public String getPhone() { // read the phone
        return phone; // give back the phone
    }

    public void setPhone(String phone) { // change the phone
        this.phone = phone; // store the new phone
    }

    public List<String> getAvailableTimes() { // read the time slots
        return availableTimes; // give back the list
    }

    public void setAvailableTimes(List<String> availableTimes) { // change the time slots
        this.availableTimes = availableTimes; // store the new list
    }
}