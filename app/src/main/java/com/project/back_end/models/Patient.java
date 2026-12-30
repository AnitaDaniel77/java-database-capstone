package com.project.back_end.models; // lives in the models package

import com.fasterxml.jackson.annotation.JsonProperty; // controls how a field shows in JSON
import jakarta.persistence.Entity; // marks the class as a table
import jakarta.persistence.GeneratedValue; // lets the database create the id
import jakarta.persistence.GenerationType; // the id strategy options
import jakarta.persistence.Id; // marks the primary key
import jakarta.validation.constraints.Email; // must look like an email
import jakarta.validation.constraints.NotNull; // field must have a value
import jakarta.validation.constraints.Pattern; // must match a pattern
import jakarta.validation.constraints.Size; // length limits

@Entity // this class becomes the patient table
public class Patient { // someone who books appointments

    @Id // primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // MySQL AUTO_INCREMENT
    private Long id; // unique patient number

    @NotNull(message = "name cannot be null") // name is required
    @Size(min = 3, max = 100, message = "name must be 3 to 100 characters") // sensible name length
    private String name; // full name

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

    @NotNull(message = "address cannot be null") // address is required
    @Size(max = 255, message = "address must be at most 255 characters") // fits the column
    private String address; // home address

    public Patient() { // empty constructor JPA needs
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

    public String getAddress() { // read the address
        return address; // give back the address
    }

    public void setAddress(String address) { // change the address
        this.address = address; // store the new address
    }
}