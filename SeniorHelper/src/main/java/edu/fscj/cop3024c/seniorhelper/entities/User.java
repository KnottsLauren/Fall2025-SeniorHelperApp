package edu.fscj.cop3024c.seniorhelper.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.Instant;
import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id", nullable = false)
    private Integer id;

    @NotNull
    @Column(name = "password", nullable = false, length = Integer.MAX_VALUE)
    private String password;

    @NotNull
    @Column(name = "username", nullable = false, length = Integer.MAX_VALUE)
    private String username;

    @Column(name = "role", length = Integer.MAX_VALUE)
    private String role;

    @Column
    @Size(max = 60)
    private String firstName;//optional

    @Column
    @Size(max = 60)
    private String lastName;//optional

    @Column
    @Email
    @Size(max = 120)
    private String email; // optional

    @Column
    @Size(max = 25)
    private String phone; // optional

    @Column
    @Past
    private LocalDate dateOfBirth; // optional

    @Column
    @Size(max = 500)
    private String notes; // optional

    @Column
    private String storedHash;

    @Column
    private String storedSalt;
    // Constructors
    public User() {}
    public User(String username, String storedHash, String storedSalt) {
        this.username = username;
        this.storedHash = storedHash;
        this.storedSalt = storedSalt;
    }

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "user_appointments",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "apt_id"))
    private Set<Appointment> appointments = new LinkedHashSet<>();
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Set<Appointment> getAppointments() {
        return appointments;
    }

    public void setAppointments(Set<Appointment> appointments) {
        this.appointments = appointments;
    }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public String getStoredHash() {return storedHash;}
    public void setStoredHash(String storedHash) { this.storedHash = storedHash; }

    public String getStoredSalt() {return storedSalt; }
    public void setStoredSalt(String storedSalt) {this.storedSalt = storedSalt;}
}