package com.gl.app.dao;

import com.gl.app.entity.Hotel;

import java.sql.SQLException;

public interface HotelDAO {
    public void addHotel(Hotel hotel) throws SQLException, ClassNotFoundException;

    public Hotel getHotel(int hotel_id) throws SQLException, ClassNotFoundException;

}
