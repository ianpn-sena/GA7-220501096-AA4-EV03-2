package com.jmteamconsulting.sgps.model.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "document_id", referencedColumnName = "id")
    private Document document;

    public User() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Document getDocument() {
        return document;
    }

    public void setDocument(Document document) {
        this.document = document;
    }

    /*@Column(unique = true, nullable = false)
    private Long idNumber;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String firstName;

    private String middleName;

    @Column(nullable = false)
    private String firstLastName;

    private String secondLastName;

    @Column(nullable = false)
    private Long phoneNumber;

    @Column(nullable = false)
    private String country;

    @Column(nullable = false)
    private String department;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String address1;

    private String address2;

    private Integer zipCode;

    public User() {

    }
 
    public User(Long id, Long idNumber, String email, String firstName, String middleName, String firstLastName, String secondLastName, Long phoneNumber, String country, String department, String city, String address1, String address2, Integer zipCode) {
        this.id = id;

        this.setIdNumber(idNumber);
        this.setEmail(email);
        this.setFirstName(firstName);
        this.setMiddleName(middleName);
        this.setFirstLastName(firstLastName);
        this.setSecondLastName(secondLastName);
        this.setPhoneNumber(phoneNumber);
        this.setCountry(country);
        this.setDepartment(department);
        this.setCity(city);
        this.setAddress1(address1);
        this.setAddress2(address2);
        this.setZipCode(zipCode);
    }

    public User(Long idNumber, String email, String firstName, String middleName, String firstLastName, String secondLastName, Long phoneNumber, String country, String department, String city, String address1, String address2, Integer zipCode) {
        this(null, idNumber, email, firstName, middleName, firstLastName, secondLastName, phoneNumber, country, department, city, address1, address2, zipCode);
    }

    public static User fromUser(Long id, User user) {
        User newUser = new User(
            id,
            user.idNumber,
            user.email,
            user.firstName,
            user.middleName,
            user.firstLastName,
            user.secondLastName,
            user.phoneNumber,
            user.country,
            user.department,
            user.city,
            user.address1,
            user.address2,
            user.zipCode
        );

        return newUser;
    }

    public void setIdNumber(Long idNumber) {
        this.idNumber = idNumber == null ? null : idNumber;
    }

    public void setEmail(String email) {
        this.email = email == null ? null : (email.trim().equals("") ? null : email.trim());
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName == null ? null : (firstName.trim().equals("") ? null : firstName.trim());
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName == null ? null : (middleName.trim().equals("") ? null : middleName.trim());
    }

    public void setFirstLastName(String firstLastName) {
        this.firstLastName = firstLastName == null ? null : (firstLastName.trim().equals("") ? null : firstLastName.trim());
    }

    public void setSecondLastName(String secondLastName) {
        this.secondLastName = secondLastName == null ? null : (secondLastName.trim().equals("") ? null : secondLastName.trim());
    }

    public void setPhoneNumber(Long phoneNumber) {
        this.phoneNumber = phoneNumber == null ? null : phoneNumber;
    }

    public void setCountry(String country) {
        this.country = country == null ? null : (country.trim().equals("") ? null : country.trim());
    }

    public void setDepartment(String department) {
        this.department = department == null ? null : (department.trim().equals("") ? null : department.trim());
    }

    public void setCity(String city) {
        this.city = city == null ? null : (city.trim().equals("") ? null : city.trim());
    }

    public void setAddress1(String address1) {
        this.address1 = address1 == null ? null : (address1.trim().equals("") ? null : address1.trim());
    }

    public void setAddress2(String address2) {
        this.address2 = address2 == null ? null : (address2.trim().equals("") ? null : address2.trim());
    }

    public void setZipCode(Integer zipCode) {
        this.zipCode = zipCode == null ? null : zipCode;
    }

    public Long getId() {
        return this.id;
    }

    public Long getIdNumber() {
        return this.idNumber;
    }

    public String getEmail() {
        return this.email;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getMiddleName() {
        return this.middleName;
    }

    public String getFirstLastName() {
        return this.firstLastName;
    }

    public String getSecondLastName() {
        return this.secondLastName;
    }

    public Long getPhoneNumber() {
        return this.phoneNumber;
    }

    public String getCountry() {
        return this.country;
    }

    public String getDepartment() {
        return this.department;
    }

    public String getCity() {
        return this.city;
    }

    public String getAddress1() {
        return this.address1;
    }

    public String getAddress2() {
        return this.address2;
    }

    public Integer getZipCode() {
        return this.zipCode;
    }*/
}
