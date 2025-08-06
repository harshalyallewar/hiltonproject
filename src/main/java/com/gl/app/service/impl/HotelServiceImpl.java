package com.gl.app.service.impl;

import com.gl.app.dao.GuestDAO;
import com.gl.app.dao.HotelDAO;
import com.gl.app.entity.Hotel;
import com.gl.app.service.HotelService;

import java.sql.SQLException;

public class HotelServiceImpl implements HotelService {

    HotelDAO hotelDAO;

    public HotelServiceImpl(HotelDAO hotelDAO){
        this.hotelDAO=hotelDAO;
    }

    @Override
    public void addHotel(Hotel hotel) throws SQLException, ClassNotFoundException {
        hotelDAO.addHotel(hotel);
    }

    @Override
    public Hotel getHotel(int hotel_id) throws SQLException, ClassNotFoundException {
        return hotelDAO.getHotel(hotel_id);
    }
}
