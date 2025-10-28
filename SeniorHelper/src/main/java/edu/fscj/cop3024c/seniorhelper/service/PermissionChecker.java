package edu.fscj.cop3024c.seniorhelper.service;

import edu.fscj.cop3024c.seniorhelper.entities.User;
import edu.fscj.cop3024c.seniorhelper.repository.CareLinkRepository;
import edu.fscj.cop3024c.seniorhelper.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class PermissionChecker {

    private final UserRepository users;
    private final CareLinkRepository links;

    public PermissionChecker(UserRepository users, CareLinkRepository links) {
        this.users = users;
        this.links = links;
    }

    public boolean hasPermission(User requester, Integer seniorId) {
        return switch (requester.getRole()) {
            case ADMIN -> true;
            case SENIOR -> requester.getId().equals(seniorId);
            case CAREGIVER, FAMILY -> links.existsByCaregiver_IdAndSenior_Id(requester.getId(), seniorId);
        };
    }
}

