package edu.fscj.cop3024c.seniorhelper.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import edu.fscj.cop3024c.seniorhelper.enums.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import java.util.LinkedHashSet;
import java.time.LocalDate;
import java.util.Set;

@Entity
@Table(name = "users", uniqueConstraints = @UniqueConstraint(columnNames = "username"))
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY) // id is server-managed
    private Integer id;

    @NotBlank
    @Column(nullable = false)
    private String username;

    @NotBlank
    @Column(nullable = false)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY) // never send back to clients
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;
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

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }


    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public Set<Appointment> getAppointments() {
        return appointments;
    }

    public void setAppointment(Set<Appointment> appointments) {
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
