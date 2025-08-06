package com.gl.app.service;

import com.gl.app.entity.Guest;

import java.sql.SQLException;

public interface GuestService {
    public void addGuest(Guest guest) throws SQLException, ClassNotFoundException;

}
