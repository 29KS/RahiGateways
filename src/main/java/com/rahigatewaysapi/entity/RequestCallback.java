package com.rahigatewaysapi.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "request_callback")
public class RequestCallback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private String phone;

    private Integer noOfPassengers;

    private LocalDate travelDate;

    @Column(length = 1000)
    private String message;

    // Many callbacks → One package
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "package_id")
    private PackageEntity pkg;

    // ---------- getters / setters ----------

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public Integer getNoOfPassengers() { return noOfPassengers; }
    public void setNoOfPassengers(Integer noOfPassengers) {
        this.noOfPassengers = noOfPassengers;
    }

    public LocalDate getTravelDate() { return travelDate; }
    public void setTravelDate(LocalDate travelDate) {
        this.travelDate = travelDate;
    }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public PackageEntity getPkg() { return pkg; }
    public void setPkg(PackageEntity pkg) { this.pkg = pkg; }
}
