/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package db;

import customexception.FailureException;
import static db.MoviesDb.conn;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import model.Movies;
import model.ShowTimes;

/**
 *
 * @author talha
 */
public class ShowTimeDB {

    private static Connection conn = DBConnectionManager.getConnection();

    public static void insertShowtime(String movieTitle, int theaterNumber, int price, String showtime) throws FailureException {
        String getMovieIDQuery = "SELECT MovieID FROM movies WHERE Title = ?";
        String getTheaterIDQuery = "SELECT TheaterID , TotalSeats FROM theaters WHERE TheaterNumber = ?";
        String insertShowtimeQuery = "INSERT INTO showtimes (MovieID, TheaterID, Showtime, AvailableSeats, Price) VALUES (?, ?, ?, ?,?)";

        try {
            conn.setAutoCommit(false); // Begin transaction

            // Step 1: Get the MovieID for the given movie title
            int movieID;
            try (PreparedStatement ps = conn.prepareStatement(getMovieIDQuery)) {
                ps.setString(1, movieTitle);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        movieID = rs.getInt("MovieID");
                    } else {
                        throw new FailureException("Movie not found with title: " + movieTitle);
                    }
                }
            }

            // Step 2: Get the TheaterID for the given theater number
            int theaterID, totalSeats;
            try (PreparedStatement ps = conn.prepareStatement(getTheaterIDQuery)) {
                ps.setInt(1, theaterNumber);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        theaterID = rs.getInt("TheaterID");
                        totalSeats = rs.getInt("TotalSeats");

                    } else {
                        throw new FailureException("Theater not found with number: " + theaterNumber);
                    }
                }
            }

            // Step 3: Insert the showtime into the database
            try (PreparedStatement ps = conn.prepareStatement(insertShowtimeQuery)) {
                ps.setInt(1, movieID);
                ps.setInt(2, theaterID);
                ps.setString(3, showtime); // showtime is a string in 'YYYY-MM-DD HH:MM:SS' format
                ps.setInt(4, totalSeats);
                ps.setInt(5, price);

                int rowsInserted = ps.executeUpdate();
                if (rowsInserted > 0) {
                    conn.commit(); // Commit transaction

                } else {
                    conn.rollback(); // Rollback if insertion fails
                    throw new FailureException("Failed to insert showtime.");
                }
            }

            conn.setAutoCommit(true);//set auto commit ko dobara normal krdia.
        } catch (SQLException e) {
            throw new FailureException("Database error: " + e.getMessage());
        }
    }
    //function to get all showtimes
    public static ArrayList<ShowTimes> getAllShowtimes() throws FailureException {
    String SELECT_SHOWTIMES_QUERY = "SELECT s.ShowtimeID, s.AvailableSeats, s.Showtime, s.Price, t.TheaterNumber, m.Title AS movieTitle "
                                    + "FROM showtimes s "
                                    + "JOIN theaters t ON s.TheaterID = t.TheaterID "
                                    + "JOIN movies m ON s.MovieID = m.MovieID";

    ArrayList<ShowTimes> showtimesList = new ArrayList<>();

    try (PreparedStatement ps = conn.prepareStatement(SELECT_SHOWTIMES_QUERY);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            int showtimeID = rs.getInt("ShowtimeID");
            int availableSeats = rs.getInt("AvailableSeats");
            String showtime = rs.getString("Showtime");
            int price = rs.getInt("Price");
            int theaterNumber = rs.getInt("TheaterNumber");
            String movieTitle = rs.getString("movieTitle"); // Include movie title

            ShowTimes showTimeObj = new ShowTimes(showtimeID, availableSeats, showtime, price, theaterNumber, movieTitle);
            showtimesList.add(showTimeObj);
        }

    } catch (SQLException e) {
        throw new FailureException("Failed to fetch all showtimes: " + e.getMessage());
    }

    return showtimesList;
}


    //function to get times of specific movies
    public static ArrayList<ShowTimes> getShowtimes(String movieTitle) throws FailureException {
        String Get_MovieID_query = "SELECT MovieID FROM movies WHERE Title = ?";
        String SELECT_SHOWTIMES_QUERY = "SELECT s.ShowtimeID, s.AvailableSeats, s.Showtime, s.Price, t.TheaterNumber "
                + "FROM showtimes s "
                + "JOIN theaters t ON s.TheaterID = t.TheaterID "
                + "WHERE s.MovieID = ?";

        ArrayList<ShowTimes> showtimesList = new ArrayList<>();

        try (PreparedStatement psMovieID = conn.prepareStatement(Get_MovieID_query)) {

            // Set the movie title parameter
            psMovieID.setString(1, movieTitle);

            try (ResultSet rsMovieID = psMovieID.executeQuery()) {
                if (rsMovieID.next()) {
                    int movieID = rsMovieID.getInt("MovieID");

                    try (PreparedStatement ps = conn.prepareStatement(SELECT_SHOWTIMES_QUERY)) {
                        ps.setInt(1, movieID);
                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                int showtimeID = rs.getInt("ShowtimeID");
                                int availableSeats = rs.getInt("AvailableSeats");
                                String showtime = rs.getString("Showtime");
                                int price = rs.getInt("Price");
                                int theaterNumber = rs.getInt("TheaterNumber");
                                

                                ShowTimes showTimeObj = new ShowTimes(showtimeID, availableSeats, showtime, price, theaterNumber);
                                showtimesList.add(showTimeObj);
                            }
                        }
                    }
                } else {
                    throw new FailureException("No movie found with the title: " + movieTitle);
                }
            }
        } catch (SQLException e) {
            throw new FailureException("Failed to fetch showtimes: " + e.getMessage());
        }

        return showtimesList;
    }

    public static int updateAvailableSeats(int showtimeID) throws FailureException {
        // SQL queries
        String getAvailableSeatsQuery = "SELECT AvailableSeats FROM showtimes WHERE ShowtimeID = ?";
        String updateAvailableSeatsQuery = "UPDATE showtimes SET AvailableSeats = AvailableSeats - 1 WHERE ShowtimeID = ?";

        int updatedSeats = -1; // Initialize to an invalid value to detect issues

        try {
            // Step 1: Get the current available seats
            try (PreparedStatement ps = conn.prepareStatement(getAvailableSeatsQuery)) {
                ps.setInt(1, showtimeID);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        updatedSeats = rs.getInt("AvailableSeats") - 1;
                        if (updatedSeats < 0) {
                            throw new FailureException("No seats available for the selected showtime.");
                        }
                    } else {
                        throw new FailureException("Showtime not found for ID: " + showtimeID);
                    }
                }
            }

            // Step 2: Update the available seats
            try (PreparedStatement ps = conn.prepareStatement(updateAvailableSeatsQuery)) {
                ps.setInt(1, showtimeID);
                int rowsUpdated = ps.executeUpdate();
                if (rowsUpdated == 0) {
                    throw new FailureException("Failed to update available seats for ShowtimeID: " + showtimeID);
                }
            }

        } catch (SQLException e) {
            throw new FailureException("Database error: " + e.getMessage());
        }

        return updatedSeats; // Return the updated available seats
    }

    public static int getTheaterIDByShowtime(int showtimeID) throws FailureException {
        String query = "SELECT TheaterID FROM showtimes WHERE ShowtimeID = ?";
        int theaterID = -1;

        try (
                PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, showtimeID);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    theaterID = rs.getInt("TheaterID");
                } else {
                    throw new FailureException("No theater found for ShowtimeID: " + showtimeID);
                }
            }

        } catch (SQLException e) {
            throw new FailureException("Database error: " + e.getMessage());
        }

        return theaterID;
    }

    
    public static String getShowtimeById(int showtimeID) throws FailureException {
    String selectShowtimeQuery = "SELECT Showtime FROM showtimes WHERE ShowtimeID = ?";

    try (
        PreparedStatement ps = conn.prepareStatement(selectShowtimeQuery)
    ) {
        ps.setInt(1, showtimeID);

        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getString("Showtime"); // Return the found showtime
            } else {
                throw new FailureException("No showtime found for the provided ID.");
            }
        }
    } catch (SQLException e) {
        throw new FailureException("Error fetching showtime: " + e.getMessage());
    }
}

    
    public static int getPriceFromId(int showtimeID) throws FailureException {
    String selectPriceQuery = "SELECT Price FROM showtimes WHERE ShowtimeID = ?";

    try (
        PreparedStatement ps = conn.prepareStatement(selectPriceQuery)
    ) {
        ps.setInt(1, showtimeID);  // Set the ShowtimeID parameter

        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("Price");  // Return the Price as int
            } else {
                throw new FailureException("No showtime found for the provided ShowtimeID.");
            }
        }
    } catch (SQLException e) {
        throw new FailureException("Error fetching price: " + e.getMessage());
    }
}

}
