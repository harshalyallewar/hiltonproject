package com.gl.app.entity;

public class Guest {
    int guestId;
    String name;
    String email;
    String phone;
    String hotelId;

    public Guest(String name, String email, String phone, String hotelId) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.hotelId = hotelId;
    }

    public int getGuestId() {
        return guestId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getHotelId() {
        return hotelId;
    }
}
