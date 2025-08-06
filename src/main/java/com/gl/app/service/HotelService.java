package com.gl.app.service;

import com.gl.app.entity.Hotel;

import java.sql.SQLException;

public interface HotelService {
    public void addHotel(Hotel hotel) throws SQLException, ClassNotFoundException;

    public Hotel getHotel(int hotel_id) throws SQLException, ClassNotFoundException;
}
