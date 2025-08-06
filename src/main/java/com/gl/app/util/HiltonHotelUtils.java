package com.gl.app.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class HiltonHotelUtils {
    private static final String URL="jdbc:postgresql://localhost:5432/hilton_hotel_management_application?currentSchema=hilton_schema";
    private static final String USER="postgres";
    private static final String PASSWORD="!2Qwerty";

    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("org.postgresql.Driver");
        Connection conn = DriverManager.getConnection(URL,USER,PASSWORD);
        return conn;
    }
}
