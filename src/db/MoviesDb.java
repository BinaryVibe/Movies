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
import model.Movies;

public class MoviesDb {

    static Connection conn = DBConnectionManager.getConnection();
    //private static int movieID = 0;
    private static final String searchQuery = "SELECT * FROM movies WHERE Title = ?";

    //method to get detais of movies
    public static ArrayList<Movies> getMoviesDetails() throws FailureException {
        ArrayList<Movies> movies = new ArrayList<>();

        //query to get details of movies
        String query = "SELECT * FROM movies";
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    int movieID = rs.getInt("MovieID");
                    String title = rs.getString("Title");
                    String genre = rs.getString("Genre");
                    int duration = rs.getInt("Duration");
                    Date releaseDate = rs.getDate("ReleaseDate");
                    double ratings = rs.getDouble("Rating");
                    String description = rs.getString("Description");

                    movies.add(new Movies(movieID, title, genre, duration, releaseDate, ratings, description));
                }

            }
        } catch (SQLException se) {
            throw new FailureException(se.getMessage());
        }
        return movies;
    } //end of function

    public static Movies searchByTitle(String movieTitle) throws FailureException {
        Movies movie = null;
        try (PreparedStatement searchStmnt = conn.prepareStatement(searchQuery)) {
            searchStmnt.setString(1, movieTitle);
            try (ResultSet rs = searchStmnt.executeQuery()) {
                if (!rs.isBeforeFirst()) {
                    throw new FailureException("Error: No data");
                }
                rs.next();
                int movieID = rs.getInt("MovieID");
                String title = rs.getString("Title");
                String genre = rs.getString("Genre");
                int duration = rs.getInt("Duration");
                Date releaseDate = rs.getDate("ReleaseDate");
                double ratings = rs.getDouble("Rating");
                String description = rs.getString("Description");

                movie = new Movies(movieID, title, genre, duration, releaseDate, ratings, description);
            } catch (SQLException ex) {
                throw new FailureException(ex.getMessage());
            }

        } catch (SQLException ex) {
            throw new FailureException(ex.getMessage());
        }
        return movie;
    }
    
    public static void deleteMovie(String title) throws FailureException{
        String deleteQuery = "DELETE FROM movies WHERE Title = ?";
        try(PreparedStatement ps = conn.prepareStatement(deleteQuery)){
        ps.setString(1, title);
        
        int rowsUpdated = ps.executeUpdate();
        if(rowsUpdated == 0){
            throw new FailureException("Failed to delete movie");
        }
        
        }catch(SQLException ex){
            throw new FailureException(ex.getMessage());
        }
    }

}
