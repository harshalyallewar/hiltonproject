package com.gl.app.entity;

public class Room {
    int roomNumber;
    public static enum type{
        SINGLE,DOUBLE
    }
    boolean available;
    int hotelId;

    String type;
    public Room(String type, boolean b, int hotId) {
        this.type=type;
        this.available=b;
        this.hotelId=hotId;
    }

    public Room(int roomNumber, String type,boolean available, int hotelId) {
        this.roomNumber = roomNumber;
        this.available = available;
        this.hotelId = hotelId;
        this.type = type;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public boolean isAvailable() {
        return available;
    }

    public int getHotelId() {
        return hotelId;
    }

    public String getType() {
        return type;
    }
}
