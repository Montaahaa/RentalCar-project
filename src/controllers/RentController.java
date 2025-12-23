package controllers;
import CarAgent.Car;
import controllers.CarController;

import CarAgent.Rental;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class RentController {
    private Connection con;

    // Constructor to initialize connection
    public RentController(Connection con) {
        this.con = con;
    }

    // Method to create a new rental
    public void createRent(LocalDate dateDeb, LocalDate dateFin, int carId, int clientCin) throws SQLException {
        /* get the car with carId to check dispo */
        CarController carController = new CarController(con);
        Car car = carController.getCarById(carId);
        if (car.getDisponibilite() == 1) {

            String query = "INSERT INTO location (date_deb, date_fin, carId, clientCin) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(query)) {
                ps.setObject(1, dateDeb); // Use LocalDate
                ps.setObject(2, dateFin);
                ps.setInt(3, carId);
                ps.setInt(4, clientCin);

                ps.executeUpdate();
                System.out.println("Rental created successfully!");

                /* update car dispo */
                carController.changeAvailability(carId, 0);
            }
        }
        else {
            System.out.println("car is not available at ze moment !");
        }

    }

    // Method to delete a rental by its ID
    public void deleteRent(int rentalId) throws SQLException {
        String query = "DELETE FROM rental WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, rentalId);
            int rowsDeleted = ps.executeUpdate();
            if (rowsDeleted > 0) {
                System.out.println("Rental deleted successfully!");
            } else {
                System.out.println("No rental found with the given ID.");
            }
        }
    }

    // Method to calculate the total price of a rental
    public double getTotalPrice(int rentalId) throws SQLException {
        String query = "SELECT l.date_deb, l.date_fin, c.price FROM location l JOIN car c ON l.carId = c.id WHERE l.id = ?";

        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, rentalId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    // Extract the rental details
                    java.sql.Date dateDeb = rs.getDate("date_deb");
                    java.sql.Date dateFin = rs.getDate("date_fin");
                    double pricePerDay = rs.getDouble("price");

                    // Calculate the total price
                    long days = ChronoUnit.DAYS.between(dateDeb.toLocalDate(), dateFin.toLocalDate());
                    return days * pricePerDay;
                } else {
                    throw new SQLException("La location avec cet ID n'existe pas");
                }
            }
        }
    }
}
