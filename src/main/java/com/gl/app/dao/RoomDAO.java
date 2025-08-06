package com.gl.app.dao;

import com.gl.app.entity.Room;

import java.sql.SQLException;
import java.util.List;

public interface RoomDAO {
    public void addRoom(Room room) throws SQLException, ClassNotFoundException;
    public List<Room> getRoomsForHotel(int hotel_id) throws SQLException, ClassNotFoundException;
    public Room getRoom(int room_id) throws SQLException, ClassNotFoundException;
}
