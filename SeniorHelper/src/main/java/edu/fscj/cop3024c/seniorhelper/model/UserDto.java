package edu.fscj.cop3024c.seniorhelper.model;

public class UserDto {
    private Integer id;
    private String username;

    private String role;


    public UserDto(Integer id, String roles,
                   String username) {
        this.id = id;
        this.username = username;
        this.role = role;

    }

    public Integer getId() { return id; }


    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }

}
