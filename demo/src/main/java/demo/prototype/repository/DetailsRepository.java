package demo.prototype.repository;

import demo.prototype.entity.Details;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DetailsRepository {
    List<Details> findByTitle(String title);
    void save(Details obj);
}
