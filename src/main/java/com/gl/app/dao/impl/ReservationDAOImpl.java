package com.gl.app.dao.impl;

import com.gl.app.dao.ReservationDAO;
import com.gl.app.entity.Reservation;
import com.gl.app.util.HiltonHotelUtils;

import javax.xml.transform.Result;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.List;

public class ReservationDAOImpl implements ReservationDAO {

    @Override
    public String makeReservationsForRoom(Reservation reservation) throws Exception {
        Connection conn = HiltonHotelUtils.getConnection();
        String query1="SELECT * FROM room WHERE hotel_id=? AND available= TRUE LIMIT 1";
        PreparedStatement preparedStatement =conn.prepareStatement(query1);

        preparedStatement.setInt(1,reservation.getHotelId());
        ResultSet resultSet =preparedStatement.executeQuery();
        while(resultSet.next()){

        }


        String query="INSERT INTO reservation (guest_id,hotel_id,checkindate,checkoutdate,reservationdate,status) values(?,?,?,?,?,?) RETURNING reservation_id";

        preparedStatement.setInt(1,reservation.getGuestId());
        preparedStatement.setInt(2,reservation.getHotelId());
        java.sql.Date sqlDate = java.sql.Date.valueOf(reservation.getCheckInDate());
        preparedStatement.setDate(3,sqlDate);
        preparedStatement.setDate(4,java.sql.Date.valueOf(reservation.getCheckOutDate()));
        preparedStatement.setDate(5,java.sql.Date.valueOf(reservation.getReservationDate()));
        preparedStatement.setString(6,"confirmed");
        ResultSet resultSet1=preparedStatement.executeQuery();

        int res=0;
        if(!resultSet.next()){
            res=resultSet.getInt(1);
            throw new Exception("went wrong");
        }

        resultSet.close();
        preparedStatement.close();
        conn.close();
        return "Room booked with reservation id "+res;

    }

    @Override
    public String cancelRoomReservation(int reservationId) {
        return "";
    }

    @Override
    public List<Reservation> getReservationForHotel(int hotel_id) {
        return List.of();
    }
}
