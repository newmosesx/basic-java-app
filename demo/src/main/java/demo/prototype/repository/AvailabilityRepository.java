package demo.prototype.repository;

import demo.prototype.entity.Availability;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AvailabilityRepository {
    List<Availability> findByTitle(String title);
    void save(Availability obj);
}
