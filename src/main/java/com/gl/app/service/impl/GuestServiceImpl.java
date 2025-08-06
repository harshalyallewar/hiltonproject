package com.gl.app.service.impl;

import com.gl.app.dao.GuestDAO;
import com.gl.app.entity.Guest;
import com.gl.app.service.GuestService;

import java.sql.SQLException;

public class GuestServiceImpl implements GuestService {

    GuestDAO guestDAO;

    public GuestServiceImpl(GuestDAO guestDAO){
        this.guestDAO=guestDAO;
    }
    @Override
    public void addGuest(Guest guest) throws SQLException, ClassNotFoundException {
        guestDAO.addGuest(guest);

    }
}
