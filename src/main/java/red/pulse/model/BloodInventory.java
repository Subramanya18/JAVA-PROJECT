package red.pulse.model;

import jakarta.persistence.*;

@Entity
@Table(name = "blood_inventory",
       uniqueConstraints = @UniqueConstraint(columnNames = {"hospital_id", "blood_group"}))
public class BloodInventory {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "hospital_id")
    private Hospital hospital;

    @Column(name = "blood_group")
    private String bloodGroup; // e.g. A+, O-

    private Integer unitsAvailable = 0;

    // getters / setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Hospital getHospital() { return hospital; }
    public void setHospital(Hospital hospital) { this.hospital = hospital; }
    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }
    public Integer getUnitsAvailable() { return unitsAvailable; }
    public void setUnitsAvailable(Integer unitsAvailable) { this.unitsAvailable = unitsAvailable; }
}
