package org.example.Models;

public class Hotel {
    private Long nit;
    private String address;
    private String name;

    public Hotel(Long nit, String address, String name) {
        this.nit = nit;
        this.address = address;
        this.name = name;
    }

    public Long getNit() {
        return nit;
    }

    public void setNit(Long nit) {
        this.nit = nit;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
