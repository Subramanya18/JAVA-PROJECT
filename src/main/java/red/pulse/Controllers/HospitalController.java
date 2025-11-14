package red.pulse.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import red.pulse.model.Hospital;
import red.pulse.Services.HospitalService;

import java.util.List;

@RestController
@RequestMapping("/api/hospitals")
public class HospitalController {

    @Autowired
    private HospitalService hospitalService;

    // ✅ Add new hospital
    @PostMapping("/add")
    public String addHospital(@RequestBody Hospital hospital) {
        hospitalService.addHospital(hospital);
        return "Hospital added successfully!";
    }

    // ✅ Get all hospitals
    @GetMapping("/all")
    public List<Hospital> getAllHospitals() {
        return hospitalService.getAllHospitals();
    }

    // ✅ Get hospitals by city
    @GetMapping("/city/{city}")
    public List<Hospital> getHospitalsByCity(@PathVariable String city) {
        return hospitalService.getHospitalsByCity(city);
    }
}
