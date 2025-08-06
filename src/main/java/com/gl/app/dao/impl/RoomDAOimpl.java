package com.gl.app.dao.impl;

import com.gl.app.dao.ReservationDAO;
import com.gl.app.dao.RoomDAO;
import com.gl.app.entity.Hotel;
import com.gl.app.entity.Room;
import com.gl.app.util.HiltonHotelUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class RoomDAOimpl implements RoomDAO {
    @Override
    public void addRoom(Room room) throws SQLException, ClassNotFoundException {
        Connection conn= HiltonHotelUtils.getConnection();
        String query ="INSERT INTO room(type, available, hotel_id) VALUES (CAST(? AS room_type),?,?) RETURNING room_number";
        PreparedStatement preparedStatement =conn.prepareStatement(query);

        preparedStatement.setString(1,room.getType());
        preparedStatement.setBoolean(2,room.isAvailable());
        preparedStatement.setInt(3,room.getHotelId());

       ResultSet resultSet =preparedStatement.executeQuery();
        if(resultSet.next()){
            System.out.println("Room with room number "+resultSet.getInt(1)+" created successfully");
        }
        resultSet.close();
        preparedStatement.close();
        conn.close();
    }

    @Override
    public List<Room> getRoomsForHotel(int hotel_id) throws SQLException, ClassNotFoundException {
        List<Room> rooms =new ArrayList<>();
        Connection conn= HiltonHotelUtils.getConnection();
        String query="SELECT * FROM room WHERE hotel_id=?";
        PreparedStatement preparedStatement=conn.prepareStatement(query);
        preparedStatement.setInt(1,hotel_id);
        ResultSet resultSet=preparedStatement.executeQuery();
        while(resultSet.next()){
            rooms.add(new Room(resultSet.getInt(1),resultSet.getString(2),resultSet.getBoolean(3),resultSet.getInt(4)));
        }
        return rooms;
    }

    @Override
    public Room getRoom(int room_id) throws SQLException, ClassNotFoundException {

        Room room =null;
        Connection conn= HiltonHotelUtils.getConnection();
        String query="SELECT * FROM room WHERE room_number=?";
        PreparedStatement preparedStatement=conn.prepareStatement(query);
        preparedStatement.setInt(1,room_id);
        ResultSet resultSet=preparedStatement.executeQuery();
        if(resultSet.next()){
            room= new Room(resultSet.getInt(1),resultSet.getString(2),resultSet.getBoolean(3),resultSet.getInt(4));
        }
        return room;

    }


}
