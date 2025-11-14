package red.pulse.model;

import jakarta.persistence.*;

@Entity
@Table(name = "hospitals")
public class Hospital {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long hospitalId;

    private String name;
    private String address;
    private String city;
    private String contact;

    // ✅ Default constructor
    public Hospital() {}

    // ✅ Parameterized constructor
    public Hospital(String name, String address, String city, String contact) {
        this.name = name;
        this.address = address;
        this.city = city;
        this.contact = contact;
    }

    // ✅ Getters and Setters
    public Long getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(Long hospitalId) {
        this.hospitalId = hospitalId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {   // 👈 Fix for your error
        return city;
    }

    public void setCity(String city) {   // 👈 Fix for your error
        this.city = city;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }
}
