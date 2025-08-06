package com.gl.app.service.impl;

import com.gl.app.dao.ReservationDAO;
import com.gl.app.entity.Reservation;
import com.gl.app.service.ReservationService;

import java.sql.SQLException;
import java.util.List;

public class ReservationServiceImpl implements ReservationService {

    ReservationDAO reservationDAO;

    public ReservationServiceImpl(ReservationDAO reservationDAO) {
        this.reservationDAO = reservationDAO;
    }

    @Override
    public String makeReservationsForRoom(Reservation reservation) throws Exception {
        return reservationDAO.makeReservationsForRoom(reservation);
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
