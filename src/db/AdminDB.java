package db;

import customexception.FailureException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import model.AdminDetails;

public class AdminDB {

    static Connection conn = DBConnectionManager.getConnection();

    private static final String loginQuery = "SELECT * FROM admin_details WHERE username = ? AND password = ?";
    private static final String duplicateCheckQuery = "SELECT COUNT(*) FROM admin_details WHERE username = ?";
    private static final String insertQuery = "INSERT INTO admin_details (username, password) VALUES (?, ?)";
    private static final String deleteQuery = "DELETE FROM admin_details WHERE admin_id = ?";

    /**
     * Verifies admin username and password.
     *
     * @param username The username entered by the admin.
     * @param password The password entered by the admin.
     * @return true if the username and password match, false otherwise.
     * @throws FailureException if a database error occurs.
     */
    public static boolean verifyLogin(String username, String password) throws FailureException {
        boolean isValid = false;

        try (PreparedStatement ps = conn.prepareStatement(loginQuery)) {
            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    isValid = true;
                }
            }

        } catch (SQLException se) {
            throw new FailureException("Error verifying login: " + se.getMessage());
        }

        return isValid;
    }

    /**
     * Checks if a username already exists in the database.
     *
     * @param username The username to check.
     * @return true if the username exists, false otherwise.
     * @throws FailureException if a database error occurs.
     */
    public static boolean isUsernameDuplicate(String username) throws FailureException {
        try (PreparedStatement ps = conn.prepareStatement(duplicateCheckQuery)) {
            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next() && rs.getInt(1) > 0) {
                    return true; // Username exists
                }
            }

        } catch (SQLException se) {
            throw new FailureException("Error checking username: " + se.getMessage());
        }
        return false; // Username does not exist
    }

    /**
     * Inserts a new admin into the database.
     *
     * @param username The username of the new admin.
     * @param password The password of the new admin.
     * @return true if insertion is successful, false otherwise.
     * @throws FailureException if a database error occurs.
     */
    public static boolean insertAdmin(String username, String password) throws FailureException {
        try (PreparedStatement ps = conn.prepareStatement(insertQuery)) {
            ps.setString(1, username);
            ps.setString(2, password);

            int rowsInserted = ps.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException se) {
            throw new FailureException("Error inserting admin: " + se.getMessage());
        }
    }

    public static ArrayList<AdminDetails> getAdminDetails() throws FailureException {
        ArrayList<AdminDetails> adminList = new ArrayList<>();

        String query = "SELECT * FROM admin_details";
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    int Admin_id = rs.getInt("admin_id");
                    String Username = rs.getString("username");
                    String Password = rs.getString("password");

                    adminList.add(new AdminDetails(Admin_id, Username, Password));
                }
            }

        } catch (SQLException se) {
            throw new FailureException(se.getMessage());
        }
        return adminList;
    }

    public static void deleteAdmin(int Admin_id) throws FailureException {
        try (PreparedStatement ps = conn.prepareStatement(deleteQuery)) {
            ps.setInt(1, Admin_id);

            int rowsUpdated = ps.executeUpdate();
            if (rowsUpdated == 0) {
                throw new FailureException("Failed to delete admin");
            }

        } catch (SQLException ex) {
            throw new FailureException(ex.getMessage());
        }
    }
}
