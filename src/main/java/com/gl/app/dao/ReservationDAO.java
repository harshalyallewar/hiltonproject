package com.gl.app.dao;

import com.gl.app.entity.Reservation;

import java.sql.SQLException;
import java.util.List;

public interface ReservationDAO {
    public String makeReservationsForRoom(Reservation reservation) throws Exception;

    public  String cancelRoomReservation(int reservationId);

    public List<Reservation> getReservationForHotel(int hotel_id);
}
