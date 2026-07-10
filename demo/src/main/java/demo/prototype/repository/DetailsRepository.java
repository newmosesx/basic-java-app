package demo.prototype.repository;

import demo.prototype.entity.Details;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DetailsRepository extends JpaRepository<Details, Integer> {
    Optional<List<Details>> findByTitle(String title);
}
