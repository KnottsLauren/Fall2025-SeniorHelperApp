package edu.fscj.cop3024c.seniorhelper.service;

import edu.fscj.cop3024c.seniorhelper.entities.User;
import edu.fscj.cop3024c.seniorhelper.enums.Role;
import edu.fscj.cop3024c.seniorhelper.repository.CareLinkRepository;
import edu.fscj.cop3024c.seniorhelper.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class PermissionChecker {

    private final UserRepository users;
    private final CareLinkRepository links;

    public PermissionChecker(UserRepository users, CareLinkRepository links) {
        this.users = users;
        this.links = links;
    }

    public boolean hasViewPermission(Integer requesterId, Integer seniorId) {
        User u = users.findById(requesterId)
                .orElseThrow(() -> new EntityNotFoundException("User not found: " + requesterId));

        if (u.getRole() == Role.ADMIN) return true;
        if (u.getRole() == Role.SENIOR) return u.getId().equals(seniorId);
        if (u.getRole() == Role.CAREGIVER) {
            return links.existsByCaregiver_IdAndSenior_Id(u.getId(), seniorId);
        }
        if (u.getRole() == Role.FAMILY) {
            return links.existsByCaregiver_IdAndSenior_Id(u.getId(), seniorId);
        }
        return false;
    }

    public boolean hasManageAppointmentPermission(Integer requesterId, Integer seniorId) {
        User u = users.findById(requesterId)
                .orElseThrow(() -> new EntityNotFoundException("User not found: " + requesterId));

        if (u.getRole() == Role.ADMIN) return true;
        if (u.getRole() == Role.SENIOR) return u.getId().equals(seniorId);
        if (u.getRole() == Role.CAREGIVER) {
            return links.existsByCaregiver_IdAndSenior_Id(u.getId(), seniorId);
        }
        if (u.getRole() == Role.FAMILY) {
            return links.existsByCaregiver_IdAndSenior_Id(u.getId(), seniorId);
        }
        return false;
    }

    public boolean canViewSenior(Integer requesterId, Integer seniorId) {
        return hasViewPermission(requesterId, seniorId);
    }

    public boolean canManageSenior(Integer requesterId, Integer seniorId) {
        return hasManageAppointmentPermission(requesterId, seniorId);
    }

    public boolean canManageAppointment(Integer requesterId, Integer seniorId) {
        return hasManageAppointmentPermission(requesterId, seniorId);
    }
}

