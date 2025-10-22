package edu.fscj.cop3024c.seniorhelper.model;

import edu.fscj.cop3024c.seniorhelper.enums.Role;

import java.util.Set;

public class UserDto {
    private Set<String> appointmentTitles;
    private Integer id;
    private String username;
    private String password;
    private Role role;

    public UserDto() {}
    public UserDto(Integer id, String username, Role role, Set<String> appointmentTitles) {
        this.id = id;
        this.username = username;
        this.role = role;
        this.appointmentTitles = appointmentTitles;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getUsername() {return username;}
    public void setUsername(String username) { this.username = username; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public void setAppointmentTitles(Set<String> appointmentTitles) { this.appointmentTitles = appointmentTitles; }
    // Old version. public Set<String> setAppointmentTitles() { return appointmentTitles; }
    public Set<String> getAppointmentTitles() { return appointmentTitles; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
