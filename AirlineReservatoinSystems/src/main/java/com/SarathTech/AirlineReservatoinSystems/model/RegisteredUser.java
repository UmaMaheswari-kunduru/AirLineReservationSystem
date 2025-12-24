package com.SarathTech.AirlineReservatoinSystems.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "register_user")
public class RegisteredUser {

    @Id
    @Column(name = "passenger_ID")
    private Integer passengerId;

    @Column(name = "num_of_times_booked")
    private Integer numOfTimesBooked;

    @Column(name = "gender")
    private String gender;

    @Column(name = "phone_number")  // updated column name if needed
    private Long phoneNumber;

    @Column(name = "address")
    private String address;

    @Column(name = "city")
    private String city;

    @Column(name = "country")
    private String country;

    @Column(name = "username")
    private String username;

    @Column(name = "password")
    private String password;

    @Column(name = "postal_code")
    private String postalCode;

    @Column(name = "type_ID")
    private String typeId;

    @OneToOne
    @JoinColumn(name = "passenger_ID")
    @MapsId
    private Passenger passenger;

    // Default constructor
    public RegisteredUser() {}

    // Parameterized constructor (removed passengerId parameter to prevent manual ID assignment)
    public RegisteredUser(Integer numOfTimesBooked, String gender,
                          Long phoneNumber, String address, String city, String country,
                          String username, String password, String postalCode, String typeId) {
        this.numOfTimesBooked = numOfTimesBooked;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.city = city;
        this.country = country;
        this.username = username;
        this.password = password;
        this.postalCode = postalCode;
        this.typeId = typeId;
    }

    // Getters and Setters
    public Integer getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(Integer passengerId) {
        this.passengerId = passengerId;
    }

    public Integer getNumOfTimesBooked() {
        return numOfTimesBooked;
    }

    public void setNumOfTimesBooked(Integer numOfTimesBooked) {
        this.numOfTimesBooked = numOfTimesBooked;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Long getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(Long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getTypeId() {
        return typeId;
    }

    public void setTypeId(String typeId) {
        this.typeId = typeId;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }
}
