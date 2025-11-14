package red.pulse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import red.pulse.model.Hospital;

import java.util.List;

@Repository
public interface HospitalRepository extends JpaRepository<Hospital, Long> {

    // Custom query method to find hospitals by city (case-insensitive)
    List<Hospital> findByCityIgnoreCase(String city);
}
