package controllers;

import CarAgent.Client;
import config.Connect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClientController {
    private Connection con;

    // Constructor to initialize connection
    public ClientController(Connection con) {
        this.con = con;
    }

    // Method to add a client to the database
    public void addClient(Client client) throws SQLException {
        String query = "INSERT INTO clients (cin, first_name, last_name, email, tel, adress) VALUES (? ,?, ?, ?, ?, ?)";
        
        Connection con = Connect.getConnection();

        try (PreparedStatement ps = con.prepareStatement(query/*, PreparedStatement.RETURN_GENERATED_KEYS)*/)) {
            // Set values for placeholders
            ps.setInt(1, client.getcin()); // 'cin'
            ps.setString(2, client.getPrenom()); // 'prenom'
            ps.setString(3, client.getNom());    // 'nom'
            ps.setString(4, client.getEmail());  // 'email'
            ps.setInt(5, client.getnumTel());  // 'phone'
            ps.setString(6, client.getAdresse());  // 'adress'
            ps.executeUpdate();
            
            /*try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    client.setcin
                    (rs.getInt(1));
                }
            } catch (SQLException e) {
                e.printStackTrace();
                throw e;
            }*/
        }
    }

    public void deleteClient(int cin) throws SQLException {
        String query = "DELETE FROM clients WHERE cin = ?";
        Connection con = Connect.getConnection();
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, cin);
            ps.executeUpdate();
        }
    }

    public void updateClient(Client client, int cin) throws SQLException {
        String query = "UPDATE clients SET cin = ?,first_name = ?, last_name = ?, email = ?, tel = ?, adress = ? WHERE cin = ?";
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, client.getcin());
            ps.setString(2, client.getPrenom());
            ps.setString(3, client.getNom());
            ps.setString(4, client.getEmail());
            ps.setInt(5, client.getnumTel());
            ps.setString(6, client.getAdresse());
            ps.setInt(7, cin);

            int rowsUpdated = ps.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Client updated succesfully !");
            } else
                System.out.println("error in client update !");
        }
    }

    public List<Client> getAllClients() throws SQLException {
        List<Client> clients = new ArrayList<>();
        String query = "SELECT * FROM clients";
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Client client = new Client(
                        rs.getInt("cin"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("email"),
                        rs.getInt("tel"),
                        rs.getString("adress")
                );

                clients.add(client);
            }
        }
        return clients;
    }
}
