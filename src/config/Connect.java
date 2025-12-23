package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connect {
    private static Connection con;
    public static void connectdb() {
        try {
            System.out.println("Connecting to database...");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/car_rental_agency","root","");
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    public static Connection getConnection() {
        return con;
    }
}
