package edu.fscj.cop3024c.seniorhelper.service;

import edu.fscj.cop3024c.seniorhelper.entities.User;
import java.util.List;

public interface UserService {
    List<User> findAllSeniors();
    User findByIdAndRole(Integer id, String role);
    User save(User user);
    User update(Integer id, User user);
    void delete(Integer id);
}

