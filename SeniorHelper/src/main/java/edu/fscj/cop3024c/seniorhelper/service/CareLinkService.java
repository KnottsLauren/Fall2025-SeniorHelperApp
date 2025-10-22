package edu.fscj.cop3024c.seniorhelper.service;

import edu.fscj.cop3024c.seniorhelper.entities.CareLink;
import edu.fscj.cop3024c.seniorhelper.entities.User;
import edu.fscj.cop3024c.seniorhelper.repository.CareLinkRepository;
import edu.fscj.cop3024c.seniorhelper.repository.UserRepository;
import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CareLinkService {
    private final CareLinkRepository links;
    private final UserRepository users;

    public CareLinkService(CareLinkRepository links, UserRepository users) {
        this.links = links;
        this.users = users;
    }

    @Transactional
    public CareLink add(Integer caregiverId, Integer seniorId) {
        if (links.existsByCaregiver_IdAndSenior_Id(caregiverId, seniorId)) {
            throw new EntityExistsException("Link already exists");
        }

        User caregiver = users.findById(caregiverId)
                .orElseThrow(() -> new EntityNotFoundException("Caregiver not found: " + caregiverId));
        User senior = users.findById(seniorId)
                .orElseThrow(() -> new EntityNotFoundException("Senior not found: " + seniorId));

        CareLink link = new CareLink();
        link.setCaregiver(caregiver);
        link.setSenior(senior);
        return links.save(link);
    }

    public List<CareLink> forCaregiver(Integer caregiverId) {
        return links.findAllByCaregiver_Id(caregiverId);
    }

    public List<CareLink> forSenior(Integer seniorId) {
        return links.findAllBySenior_Id(seniorId);
    }

    @Transactional
    public long remove(Integer caregiverId, Integer seniorId) {
        return links.deleteByCaregiver_IdAndSenior_Id(caregiverId, seniorId);
    }
}
