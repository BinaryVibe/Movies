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
import model.Customers;

/**
 *
 * @author FARAZ AHMED
 */
public class CustomerDB {

    static Connection conn = DBConnectionManager.getConnection();
    private static final String searchQuery = "SELECT * FROM customers WHERE FirstName = ?";
    // method to get detail of customers

    public static ArrayList<Customers> getCustomerDetails() throws FailureException {
        ArrayList<Customers> customers = new ArrayList<>();
        // query to get detail of customers
        String query = "SELECT * FROM Customers";
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    int CustomerID = rs.getInt("CustomerID");
                    String FirstName = rs.getString("FirstName");
                    String LastName = rs.getString("LastName");
                    String Email = rs.getString("Email");
                    String Phone = rs.getString("Phone");

                    customers.add(new Customers(CustomerID, FirstName, LastName, Email, Phone));
                }
            }

        } catch (SQLException se) {
            throw new FailureException(se.getMessage());
        }
        return customers;
    }

    //end of function
    public static Customers searchByTitle(String firstName) throws FailureException {
        Customers customer = null;
        try (PreparedStatement searchStmnt = conn.prepareStatement(searchQuery)) {
            searchStmnt.setString(1, firstName);
            try (ResultSet rs = searchStmnt.executeQuery()) {
                if (!rs.isBeforeFirst()) {
                    throw new FailureException("Error: No data");
                }
                rs.next();
                int CustomerID = rs.getInt("CustomerID");
                String FirstName = rs.getString("FirstName");
                String LastName = rs.getString("LastName");
                String Email = rs.getString("Email");
                String Phone = rs.getString("Phone");

                customer = new Customers(CustomerID, FirstName, LastName, Email, Phone);
            } catch (SQLException ex) {
                throw new FailureException(ex.getMessage());
            }

        } catch (SQLException ex) {
            throw new FailureException(ex.getMessage());
        }
        return customer;
    } // end of search by title function

    public static void deleteCustomer(int customerId) throws FailureException {
        String deleteQuery = "DELETE FROM Customers WHERE CustomerID = ?";
        try (PreparedStatement ps = conn.prepareStatement(deleteQuery)) {
            ps.setInt(1, customerId);

            int rowsUpdated = ps.executeUpdate();
            if (rowsUpdated == 0) {
                throw new FailureException("Failed to delete customer. No matching record found.");
            }
        } catch (SQLException ex) {
            throw new FailureException("Database Error: " + ex.getMessage());
        }
    }

    public static int insertCustomer(String firstName, String lastName, String email, String phoneNo) throws FailureException {
        String insertQuery = "INSERT INTO customers (FirstName, LastName, Email, Phone) VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(insertQuery, PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, firstName);
            ps.setString(2, lastName);
            ps.setString(3, email);
            ps.setString(4, phoneNo);

            int rowsInserted = ps.executeUpdate();

            if (rowsInserted == 0) {
                throw new FailureException("Failed to insert customer.");
            }

            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1); 
                } else {
                    throw new FailureException("Failed to retrieve customer ID.");
                }
            }
        } catch (SQLException e) {
            throw new FailureException("Database error: " + e.getMessage());
        }
    }
}
