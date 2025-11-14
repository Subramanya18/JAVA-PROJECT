package red.pulse.Services;

import org.springframework.stereotype.Service;
import red.pulse.model.BloodInventory;
import red.pulse.model.Hospital;
import red.pulse.repository.BloodInventoryRepository;
import red.pulse.repository.HospitalRepository;

import java.util.List;
import java.util.Optional;

@Service
public class InventoryService {
    private final BloodInventoryRepository repo;
    private final HospitalRepository hospitalRepo;

    public InventoryService(BloodInventoryRepository repo, HospitalRepository hospitalRepo) {
        this.repo = repo;
        this.hospitalRepo = hospitalRepo;
    }

    public BloodInventory addOrUpdate(Long hospitalId, String group, Integer units) {
        Hospital hospital = hospitalRepo.findById(hospitalId).orElseThrow();
        Optional<BloodInventory> opt = repo.findByHospitalHospitalIdAndBloodGroup(hospitalId, group);
        BloodInventory inv = opt.orElseGet(() -> {
            BloodInventory b = new BloodInventory();
            b.setHospital(hospital);
            b.setBloodGroup(group);
            return b;
        });
        inv.setUnitsAvailable(units);
        return repo.save(inv);
    }

    public List<BloodInventory> getByHospital(Long hospitalId) {
        return repo.findByHospitalHospitalId(hospitalId);
    }
}
