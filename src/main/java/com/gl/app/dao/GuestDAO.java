package com.gl.app.dao;

import com.gl.app.entity.Guest;

import java.sql.SQLException;

public interface GuestDAO {
    public void addGuest(Guest guest) throws SQLException, ClassNotFoundException;


}
