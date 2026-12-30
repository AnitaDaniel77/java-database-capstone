package com.project.back_end.models; // lives in the models package

import com.fasterxml.jackson.annotation.JsonProperty; // controls how a field shows in JSON
import jakarta.persistence.Entity; // marks the class as a table
import jakarta.persistence.GeneratedValue; // lets the database create the id
import jakarta.persistence.GenerationType; // the id strategy options
import jakarta.persistence.Id; // marks the primary key
import jakarta.validation.constraints.NotNull; // field must have a value

@Entity // this class becomes the admin table
public class Admin { // a system administrator

    @Id // primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // MySQL AUTO_INCREMENT
    private Long id; // unique admin number

    @NotNull(message = "username cannot be null") // username is required
    private String username; // used to log in

    @NotNull(message = "password cannot be null") // password is required
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY) // accepted on POST, never sent back
    private String password; // login password

    public Admin() { // empty constructor JPA needs
    }

    public Long getId() { // read the id
        return id; // give back the id
    }

    public void setId(Long id) { // change the id
        this.id = id; // store the new id
    }

    public String getUsername() { // read the username
        return username; // give back the username
    }

    public void setUsername(String username) { // change the username
        this.username = username; // store the new username
    }

    public String getPassword() { // read the password (inside the app only)
        return password; // give back the password
    }

    public void setPassword(String password) { // change the password
        this.password = password; // store the new password
    }
}