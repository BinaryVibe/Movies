/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Timestamp;

/**
 *
 * @author talha
 */
public class Tickets {
    private int TicketID;
    private String Showtime;
    private String movieTitle;
    private int CustomerID;
    private int SetNumber;
    private Timestamp PurchaseDate;

    public Tickets(int TicketID, String Showtime, int CustomerID, int SetNumber, Timestamp PurchaseDate) {
        this.TicketID = TicketID;
        this.Showtime = Showtime;
        this.CustomerID = CustomerID;
        this.SetNumber = SetNumber;
     
        this.PurchaseDate = PurchaseDate;
    }

    public Tickets(String Showtime, String movieTitle, int CustomerID, int SetNumber, Timestamp PurchaseDate) {
        this.Showtime = Showtime;
        this.movieTitle = movieTitle;
        this.CustomerID = CustomerID;
        this.SetNumber = SetNumber;
      
        this.PurchaseDate = PurchaseDate;
    }

    public Tickets(int TicketID, String Showtime, String movieTitle, int CustomerID, int SetNumber, Timestamp PurchaseDate) {
        this.TicketID = TicketID;
        this.Showtime = Showtime;
        this.movieTitle = movieTitle;
        this.CustomerID = CustomerID;
        this.SetNumber = SetNumber;
        this.PurchaseDate = PurchaseDate;
    }
    
    

    
    

    public int getTicketID() {
        return TicketID;
    }

    public void setTicketID(int TicketID) {
        this.TicketID = TicketID;
    }

    public String getShowtime() {
        return Showtime;
    }

    public void setShowtime(String Showtime) {
        this.Showtime = Showtime;
    }

    public int getCustomerID() {
        return CustomerID;
    }

    public void setCustomerID(int CustomerID) {
        this.CustomerID = CustomerID;
    }

    public int getSetNumber() {
        return SetNumber;
    }

    public void setSetNumber(int SetNumber) {
        this.SetNumber = SetNumber;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public void setMovieTitle(String movieTitle) {
        this.movieTitle = movieTitle;
    }


    public Timestamp getPurchaseDate() {
        return PurchaseDate;
    }

    public void setPurchaseDate(Timestamp PurchaseDate) {
        this.PurchaseDate = PurchaseDate;
    }
    
    

}
   