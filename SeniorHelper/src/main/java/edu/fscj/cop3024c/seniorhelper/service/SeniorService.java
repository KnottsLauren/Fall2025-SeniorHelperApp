package edu.fscj.cop3024c.seniorhelper.service;
// Imports
import edu.fscj.cop3024c.seniorhelper.error.NotFoundException;
import edu.fscj.cop3024c.seniorhelper.model.Senior;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class SeniorService {

    // store seniors in memory for now
    private final Map<Long, Senior> store = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong(1000);

    // list all
    public List<Senior> list() {
        return store.values().stream()
                .sorted(Comparator.comparing(Senior::getLastName)
                        .thenComparing(Senior::getFirstName))
                .toList();
    }

    // get one by id
    public Senior get(Long id) {
        Senior s = store.get(id);
        if (s == null) throw new NotFoundException("Senior not found: " + id);
        return s;
    }

    // create new
    public Senior create(Senior s) {
        long id = seq.incrementAndGet();
        s.setId(id);
        Instant now = Instant.now();
        s.setCreatedAt(now);
        s.setUpdatedAt(now);
        store.put(id, s);
        return s;
    }

    // update existing
    public Senior update(Long id, Senior input) {
        Senior existing = get(id); // throws 404 if missing
        existing.setFirstName(input.getFirstName());
        existing.setLastName(input.getLastName());
        existing.setEmail(input.getEmail());
        existing.setPhone(input.getPhone());
        existing.setDateOfBirth(input.getDateOfBirth());
        existing.setNotes(input.getNotes());
        existing.setUpdatedAt(Instant.now());
        return existing;
    }

    // delete existing
    public void delete(Long id) {
        if (store.remove(id) == null) {
            throw new NotFoundException("Senior not found: " + id);
        }
    }
}
