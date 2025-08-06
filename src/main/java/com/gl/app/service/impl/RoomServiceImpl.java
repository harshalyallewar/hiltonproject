package com.gl.app.service.impl;

import com.gl.app.dao.RoomDAO;
import com.gl.app.entity.Room;
import com.gl.app.service.RoomService;

import java.sql.SQLException;
import java.util.List;

public class RoomServiceImpl implements RoomService {

    RoomDAO roomDAO;

    public RoomServiceImpl(RoomDAO roomDAO) {
        this.roomDAO = roomDAO;
    }

    @Override
    public void addRoom(Room room) throws SQLException, ClassNotFoundException {
        roomDAO.addRoom(room);

    }

    @Override
    public List<Room> getRoomsForHotel(int hotel_id) throws SQLException, ClassNotFoundException {
        return roomDAO.getRoomsForHotel(hotel_id);
    }

    @Override
    public Room getRoom(int room_id) throws SQLException, ClassNotFoundException{
        return roomDAO.getRoom(room_id);
    };

}
