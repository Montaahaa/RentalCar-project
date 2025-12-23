package controllers;

import CarAgent.Car;
import config.Connect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarController {
    private Connection con;

    // Constructor to initialize connection
    public CarController(Connection con) {
        this.con = con;
    }

    // Method to add a car to the database
    public void addCar(Car car) throws SQLException {
        String query = "INSERT INTO car VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(query)) {
            // Set values for placeholders
            ps.setInt(1, car.getId());          // 'id'
            ps.setString(2, car.getMarque());      // 'marque'
            ps.setString(3, car.getModel());       // 'model'
            ps.setInt(4, car.getDisponibilite()); // 'disponibilité'
            System.out.println(ps.toString());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Method to delete a car by its ID
    public void deleteCar(int id) throws SQLException {
        String query = "DELETE FROM car WHERE id = ?";

        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // Method to update a car's details
    public void updateCar(Car car, int id) throws SQLException {
        String query = "UPDATE car SET id = ?, brand = ?, model = ?, dispo = ? WHERE id = ?";

        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, car.getId());
            ps.setString(2, car.getMarque());
            ps.setString(3, car.getModel());
            ps.setInt(4, car.getDisponibilite());
            ps.setInt(5, id);

            int rowsUpdated = ps.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Car updated successfully!");
            } else {
                System.out.println("Error in car update!");
            }
        }
    }

    // Method to get a list of all cars
    public List<Car> getAllCars() throws SQLException {
        List<Car> cars = new ArrayList<>();
        String query = "SELECT * FROM car";

        try (PreparedStatement ps = con.prepareStatement(query)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Car car = new Car(
                        rs.getInt("id"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getInt("dispo")
                );

                cars.add(car);
            }
        }
        return cars;
    }

    // Method to change the availability of a car
    public void changeAvailability(int id, int newAvailability) throws SQLException {
        String query = "UPDATE car SET dispo = ? WHERE id = ?";

        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, newAvailability); // Set new availability
            ps.setInt(2, id);              // Car ID

            int rowsUpdated = ps.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Car availability updated successfully!");
            } else {
                System.out.println("Error updating car availability!");
            }
        }
    }

    // Method to get a car by its ID
    public Car getCarById(int id) throws SQLException {
        String query = "SELECT * FROM car WHERE id = ?";

        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            // Check if the car with the given id exists
            if (rs.next()) {
                return new Car(
                        rs.getInt("id"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getInt("dispo")
                );
            } else {
                // No car with the given ID found
                return null;
            }
        }
    }
}
