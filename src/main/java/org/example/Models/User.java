package org.example.Models;

import java.time.LocalDate;

public class User {

    private String firstName;
    private LocalDate birthDate;
    private String secondName;
    private String firstLastName;
    private String secondLastName;
    private String document;
    private String documentType;
    private String bloodType;
    private String phoneNumber;
    private String mail;
    private Integer status;
    private float tall;
    private String address;
    private boolean haveChildren;
    private String civilStatus;
    private UserRole rol;

    public User(String firstName, LocalDate birthDate, String secondName, String firstLastName, String secondLastName, String document, String documentType, String bloodType, String phoneNumber, String mail, Integer status, Float tall, String address, boolean haveChildren, String civilStatus) {
        this.firstName = firstName;
        this.birthDate = birthDate;
        this.secondName = secondName;
        this.firstLastName = firstLastName;
        this.secondLastName = secondLastName;
        this.document = document;
        this.documentType = documentType;
        this.bloodType = bloodType;
        this.phoneNumber = phoneNumber;
        this.mail = mail;
        this.status = status;
        this.tall = tall;
        this.address = address;
        this.haveChildren = haveChildren;
        this.civilStatus = civilStatus;
    }

    public User(String firstName, Integer status, UserRole rol) {
        this.firstName = firstName;
        this.status = status;
        this.rol = rol;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getSecondName() {
        return secondName;
    }

    public void setSecondName(String secondName) {
        this.secondName = secondName;
    }

    public String getFirstLastName() {
        return firstLastName;
    }

    public void setFirstLastName(String firstLastName) {
        this.firstLastName = firstLastName;
    }

    public String getSecondLastName() {
        return secondLastName;
    }

    public void setSecondLastName(String secondLastName) {
        this.secondLastName = secondLastName;
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public String getDocumentType() {
        return documentType;
    }

    public void setDocumentType(String documentType) {
        this.documentType = documentType;
    }

    public String getBloodType() {
        return bloodType;
    }

    public void setBloodType(String bloodType) {
        this.bloodType = bloodType;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Float getTall() {
        return tall;
    }

    public void setTall(Float tall) {
        this.tall = tall;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public boolean isHaveChildren() {
        return haveChildren;
    }

    public void setHaveChildren(boolean haveChildren) {
        this.haveChildren = haveChildren;
    }

    public String getCivilStatus() {
        return civilStatus;
    }

    public void setCivilStatus(String civilStatus) {
        this.civilStatus = civilStatus;
    }

    public void setTall(float tall) {
        this.tall = tall;
    }

    public UserRole getRol() {
        return rol;
    }

    public void setRol(UserRole rol) {
        this.rol = rol;
    }
}
