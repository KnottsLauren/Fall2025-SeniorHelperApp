package edu.fscj.cop3024c.seniorhelper.service;

import edu.fscj.cop3024c.seniorhelper.entities.Appointment;
import edu.fscj.cop3024c.seniorhelper.entities.User;
import edu.fscj.cop3024c.seniorhelper.error.NotFoundException;
import edu.fscj.cop3024c.seniorhelper.model.UserDto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import edu.fscj.cop3024c.seniorhelper.repository.UserRepository;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    // store seniors in memory for now
    @Transactional(readOnly = true)
    public List<UserDto> findAll() {
        return userRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }


    @Transactional(readOnly = true)
    public UserDto findById(Integer id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(id));
        return convertToDTO(user);
    }
    @Transactional(readOnly = true)
    public User findByIdEntity(Integer id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(id));
    }


    public User save(UserDto dto) {
        User user = new User();
        user.setUsername(dto.getUsername());
        if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
            String salt = generateSalt();
            String hash = hashPassword(dto.getPassword(), salt);
            user.setStoredSalt(salt);
            user.setStoredHash(hash);
        }
        return userRepository.save(user);
    }

    // ===== Entity to DTO Conversion =====
    public UserDto convertToDTO(User user) {
        Set<String> appointmentTitles = (user.getAppointments() != null)
                ? user.getAppointments().stream()
                .map(Appointment::getTitle)
                .collect(Collectors.toSet())
                : Set.of();
        return new UserDto(
                user.getId(),
                user.getUsername(),
                user.getRole(),
                appointmentTitles
        );
    }

    // update existing
    @Transactional
    public UserDto updateUser(Integer id, UserDto userDetails) {
        User existingUser = findByIdEntity(id);
        existingUser.setUsername(userDetails.getUsername());
        if (userDetails.getPassword() != null && !
                userDetails.getPassword().isEmpty()) {
            String salt = generateSalt();
            String hash = hashPassword(userDetails.getPassword(), salt);
            existingUser.setStoredSalt(salt);
            existingUser.setStoredHash(hash);
        }
        User updatedUser = userRepository.save(existingUser);
        return convertToDTO(updatedUser);
    }

     public void deleteById(Integer id) {
        if (!userRepository.existsById(id)) {
            throw new NotFoundException(id);
        }
        userRepository.deleteById(id);
    }
    // ===== Password hashing (PBKDF2WithHmacSHA1) =====
    private static final int ITERATIONS = 65536;
    private static final int KEY_LENGTH = 256; // bits
    private static final int SALT_LEN_BYTES = 32;

    private String generateSalt() {
        byte[] salt = new byte[SALT_LEN_BYTES];
        new SecureRandom().nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }

    private String hashPassword(String password, String base64Salt) {
        try {
            char[] chars = password.toCharArray();
            byte[] salt = Base64.getDecoder().decode(base64Salt);
            PBEKeySpec spec = new PBEKeySpec(chars, salt, ITERATIONS, KEY_LENGTH);
            SecretKeyFactory skf =
                    SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
            byte[] hash = skf.generateSecret(spec).getEncoded();
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new RuntimeException("Password hashing failed", e);
        }
    }
}
}
