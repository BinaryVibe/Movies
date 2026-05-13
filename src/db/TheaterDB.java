/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package db;

import customexception.FailureException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Theaters;

/**
 *
 * @author talha
 */
public class TheaterDB {

    private static final String ShowAllquery = "SELECT TheaterID, TheaterNumber, TotalSeats FROM theaters";
    private static final String insertQuery = "INSERT INTO theaters (TheaterNumber, TotalSeats) VALUES (?, ?)";
    private static final String checkDuplicatequery = "SELECT COUNT(*) FROM theaters WHERE TheaterNumber = ?";
    private static final String deleteQuery = "DELETE FROM theaters WHERE TheaterNumber = ?";
    private static Connection conn = DBConnectionManager.getConnection();

    public static ArrayList<Theaters> getTheaterDetails() throws FailureException {
        ArrayList<Theaters> theaters = new ArrayList<>();
//Connection conn = DBConnectionManager.getConnection(); 
        try (PreparedStatement ps = conn.prepareStatement(ShowAllquery); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int theaterID = rs.getInt("TheaterID");
                int theaterNumber = rs.getInt("TheaterNumber");
                int totalSeats = rs.getInt("TotalSeats");
                theaters.add(new Theaters(theaterID, theaterNumber, totalSeats));
            }
        } catch (SQLException e) {
            throw new FailureException("Failed to fetch theater details: " + e.getMessage());
        }
        return theaters;
    }

    public static boolean insertTheater(int theaterNumber, int totalSeats) throws FailureException {

        try (PreparedStatement ps = conn.prepareStatement(insertQuery)) {
            ps.setInt(1, theaterNumber);
            ps.setInt(2, totalSeats);

            int rowsInserted = ps.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException se) {
            throw new FailureException("Error inserting theater: " + se.getMessage());
        }

    }

    public static boolean isTheaterNumberDuplicate(int theaterNumber) throws FailureException {
        //DBConnectionManager.setConnection();
        try (PreparedStatement ps = conn.prepareStatement(checkDuplicatequery)) {
            ps.setInt(1, theaterNumber);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0; // True if a duplicate exists
                }
            }
        } catch (SQLException e) {
            throw new FailureException("Error checking duplicate Theater Number: " + e.getMessage());
        }
        return false;
    }

    public static void deleteTheater(int theaterNumber) throws FailureException {
        try {
            if (conn.isClosed()) {
                System.out.println("Connection closed.");
            }
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
        try (PreparedStatement ps = conn.prepareStatement(deleteQuery)) {
            ps.setInt(1, theaterNumber);

            int rowsDeleted = ps.executeUpdate();
            if (rowsDeleted == 0) {
                throw new FailureException("Failed to delete theater");
            }

        } catch (SQLException ex) {
            throw new FailureException("Database error: " + ex.getMessage());
        }
    }

    public static int getTotalSeatsByTheaterID(int theaterID) throws FailureException {
        String query = "SELECT TotalSeats FROM theaters WHERE TheaterID = ?";
        int totalSeats = -1;

        try (
                PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, theaterID);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    totalSeats = rs.getInt("TotalSeats");
                } else {
                    throw new FailureException("No theater found for TheaterID: " + theaterID);
                }
            }

        } catch (SQLException e) {
            throw new FailureException("Database error: " + e.getMessage());
        }

        return totalSeats;
    }

}
