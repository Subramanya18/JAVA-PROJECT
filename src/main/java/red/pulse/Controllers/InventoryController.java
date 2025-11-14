package red.pulse.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import red.pulse.model.BloodInventory;
import red.pulse.Services.InventoryService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/inventory")
@CrossOrigin
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    // ✅ 1. Add or update blood inventory for a hospital
    @PostMapping("/update")
    public ResponseEntity<BloodInventory> addOrUpdate(@RequestBody Map<String, Object> body) {
        Long hospitalId = Long.valueOf(body.get("hospitalId").toString());
        String group = body.get("bloodGroup").toString();
        Integer units = Integer.valueOf(body.get("unitsAvailable").toString());

        BloodInventory updated = inventoryService.addOrUpdate(hospitalId, group, units);
        return ResponseEntity.ok(updated);
    }

    // ✅ 2. Get inventory for a specific hospital
    @GetMapping("/hospital/{hospitalId}")
    public ResponseEntity<List<BloodInventory>> getByHospital(@PathVariable Long hospitalId) {
        List<BloodInventory> inventory = inventoryService.getByHospital(hospitalId);
        return ResponseEntity.ok(inventory);
    }
}
