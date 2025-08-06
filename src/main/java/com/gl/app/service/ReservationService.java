package com.gl.app.service;

import com.gl.app.entity.Reservation;

import java.sql.SQLException;
import java.util.List;

public interface ReservationService {
    public String makeReservationsForRoom(Reservation reservation) throws Exception;

    public  String cancelRoomReservation(int reservationId);

    public List<Reservation> getReservationForHotel(int hotel_id);
}
