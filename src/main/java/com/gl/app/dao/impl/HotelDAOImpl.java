package com.gl.app.dao.impl;

import com.gl.app.dao.HotelDAO;
import com.gl.app.entity.Hotel;
import com.gl.app.util.HiltonHotelUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class HotelDAOImpl implements HotelDAO {

    @Override
    public void addHotel(Hotel hotel) throws SQLException, ClassNotFoundException {
        Connection conn= HiltonHotelUtils.getConnection();
        String query="INSERT INTO hotel (name,location) VALUES(?,?) returning hotel_id";
        PreparedStatement preparedStatement =conn.prepareStatement(query);
        preparedStatement.setString(1,hotel.getName());
        preparedStatement.setString(2,hotel.getLocation());
        ResultSet resultSet=preparedStatement.executeQuery();

        if(resultSet.next()){
            System.out.println("Hotel created with id "+resultSet.getString(1));
        }
        resultSet.close();
        preparedStatement.close();
        conn.close();


    }

    @Override
    public Hotel getHotel(int hotel_id) throws SQLException, ClassNotFoundException {

        Hotel hotel =null;

        Connection conn=HiltonHotelUtils.getConnection();
        String query="SELECT * FROM hotel WHERE hotel_id=?";
        PreparedStatement preparedStatement=conn.prepareStatement(query);
        preparedStatement.setInt(1,hotel_id);
        ResultSet resultSet=preparedStatement.executeQuery();
        if(resultSet.next()){
            hotel =new Hotel(resultSet.getInt(1),resultSet.getString(2),resultSet.getString(3));

        }

        resultSet.close();
        preparedStatement.close();
        conn.close();
        return hotel;
    }
}
