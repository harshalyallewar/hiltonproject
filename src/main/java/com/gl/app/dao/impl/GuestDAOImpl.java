package com.gl.app.dao.impl;

import com.gl.app.dao.GuestDAO;
import com.gl.app.entity.Guest;
import com.gl.app.util.HiltonHotelUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GuestDAOImpl implements GuestDAO {


    @Override
    public void addGuest(Guest guest) throws SQLException, ClassNotFoundException {
        Connection conn = HiltonHotelUtils.getConnection();
        String query ="INSERT INTO guest(name,email,phone,hotel_id) values(?,?,?,?) RETURNING guest_id";
        PreparedStatement preparedStatement =conn.prepareStatement(query);
        preparedStatement.setString(1,guest.getName());
        preparedStatement.setString(2,guest.getEmail());
        preparedStatement.setString(3,guest.getPhone());
        preparedStatement.setInt(4,Integer.parseInt(guest.getHotelId()));
        ResultSet rs =preparedStatement.executeQuery();

        if(rs.wasNull()){
            System.out.println("Guest not inserted!");
        }
        if(rs.next()){
            System.out.println("Guest with "+rs.getInt(1)+" is created successfully");
        }

        rs.close();
        preparedStatement.close();
        conn.close();



    }
}
