package edu.fscj.cop3024c.seniorhelper.Repositories;

import edu.fscj.cop3024c.seniorhelper.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<Object> findByUsername(String username);
}