package com.gl.app.entity;

public class Hotel {
    int hotelId;
    String name;
    String location;

    public Hotel(int hotelId,String name,String location){
        this.hotelId=hotelId;
        this.name=name;
        this.location=location;
    }
    public Hotel(String name,String location){
        this.name=name;
        this.location=location;
    }

    public int getHotelId() {
        return hotelId;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }


}
