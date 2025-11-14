package red.pulse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import red.pulse.model.BloodInventory;
import java.util.List;
import java.util.Optional;

public interface BloodInventoryRepository extends JpaRepository<BloodInventory, Long> {
    List<BloodInventory> findByHospitalHospitalId(Long hospitalId);
    Optional<BloodInventory> findByHospitalHospitalIdAndBloodGroup(Long hospitalId, String bloodGroup);
}
