/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package db;

import customexception.FailureException;
import java.sql.Timestamp;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Theaters;
import model.Tickets;

/**
 *
 * @author talha
 */
public class TicketDB {

    private static Connection conn = DBConnectionManager.getConnection();

    public static int createTicket(Tickets ticket, int showTimeID) throws FailureException {
        String insertTicketQuery = "INSERT INTO tickets (ShowtimeID, CustomerID, SeatNumber, PurchaseDate) "
                + "VALUES (?, ?, ?, ?)";

        try (
                PreparedStatement ps = conn.prepareStatement(insertTicketQuery, Statement.RETURN_GENERATED_KEYS)) {

            // Set parameters for the prepared statement
            ps.setInt(1, showTimeID);
            ps.setInt(2, ticket.getCustomerID());
            ps.setInt(3, ticket.getSetNumber());
            ps.setTimestamp(4, ticket.getPurchaseDate());

            // Execute the query
            int rowsInserted = ps.executeUpdate();
            if (rowsInserted == 0) {
                throw new FailureException("Failed to insert the ticket into the database.");
            }

            // Retrieve the generated TicketID
            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1); // Return the generated TicketID
                } else {
                    throw new FailureException("Failed to retrieve the TicketID.");
                }
            }

        } catch (SQLException e) {
            throw new FailureException("Database error while creating the ticket: " + e.getMessage());
        }
    }

    public static ArrayList<Tickets> getAllTickets() throws FailureException {
        ArrayList<Tickets> tickets = new ArrayList<>();
        String query = "SELECT t.TicketID, st.Showtime, m.Title AS movieTitle, t.CustomerID, t.SeatNumber, t.PurchaseDate "
                + "FROM tickets t "
                + "JOIN showtimes st ON t.ShowtimeID = st.ShowtimeID "
                + "JOIN movies m ON st.MovieID = m.MovieID";

        try (
                PreparedStatement ps = conn.prepareStatement(query); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int ticketID = rs.getInt("TicketID");
                String showtime = rs.getString("Showtime");
                String movieTitle = rs.getString("movieTitle");
                int customerID = rs.getInt("CustomerID");
                int seatNumber = rs.getInt("SeatNumber");

                Timestamp purchaseDate = rs.getTimestamp("PurchaseDate");

                tickets.add(new Tickets(ticketID, showtime, movieTitle, customerID, seatNumber, purchaseDate));

            }
        } catch (SQLException e) {
            throw new FailureException("Failed to fetch tickets: " + e.getMessage());
        }

        return tickets;
    }

    public static void deleteTicket(int ticketID) throws FailureException {
        String deleteQuery = "DELETE FROM tickets WHERE TicketID = ?";

        try (
                PreparedStatement ps = conn.prepareStatement(deleteQuery)) {

            // Set the TicketID parameter
            ps.setInt(1, ticketID);

            // Execute the query
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected == 0) {
                throw new FailureException("No ticket found with TicketID: " + ticketID);
            }

        } catch (SQLException e) {
            throw new FailureException("Database error while deleting the ticket: " + e.getMessage());
        }
    }

}
