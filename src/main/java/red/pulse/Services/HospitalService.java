package red.pulse.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import red.pulse.model.Hospital;
import red.pulse.repository.HospitalRepository;

import java.util.List;

@Service
public class HospitalService {

    @Autowired
    private HospitalRepository hospitalRepository;

    // ✅ Add new hospital
    public Hospital addHospital(Hospital hospital) {
        return hospitalRepository.save(hospital);
    }

    // ✅ Get all hospitals
    public List<Hospital> getAllHospitals() {
        return hospitalRepository.findAll();
    }

    // ✅ Get hospitals by city
    public List<Hospital> getHospitalsByCity(String city) {
        return hospitalRepository.findByCityIgnoreCase(city);
    }
}
