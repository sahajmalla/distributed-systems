package com.fulda.sahaj.demo.Users.Models;

public class Address {
    private String street;
    private String city;
    private String zipCode;
    private String country;
    private String addressType; 
    
    public Address() {
    }

    public Address(String street, String city, String zipCode, String country, String addressType) {
        this.street = street;
        this.city = city;
        this.zipCode = zipCode;
        this.country = country;
        this.addressType = addressType;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getAddressType() {
        return addressType;
    }

    public void setAddressType(String addressType) {
        this.addressType = addressType;
    }
}

