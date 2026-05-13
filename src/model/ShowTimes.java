/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;


/**
 *
 * @author talha
 */

public class ShowTimes {

    private int ShowtimeID;
    private int availableSeats;
    private String Showtime;
    private int price;
    private int TheaterNumber;
    private String movieTitle;

    public ShowTimes(int ShowtimeID, int availableSeats, String Showtime, int price, int TheaterNumber) {
        this.ShowtimeID = ShowtimeID;
        this.availableSeats = availableSeats;
        this.Showtime = Showtime;
        this.price = price;
        this.TheaterNumber = TheaterNumber;
    }

    public ShowTimes(int ShowtimeID, int availableSeats, String Showtime, int price, int TheaterNumber, String movieTitle) {
        this.ShowtimeID = ShowtimeID;
        this.availableSeats = availableSeats;
        this.Showtime = Showtime;
        this.price = price;
        this.TheaterNumber = TheaterNumber;
        this.movieTitle = movieTitle;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public void setMovieTitle(String movieTitle) {
        this.movieTitle = movieTitle;
    }

    

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    

  

    public int getShowtimeID() {
        return ShowtimeID;
    }

   

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    

    public String getShowtime() {
        return Showtime;
    }

    public int getTheaterNumber() {
        return TheaterNumber;
    }

    public void setShowtimeID(int ShowtimeID) {
        this.ShowtimeID = ShowtimeID;
    }

   

    public void setShowtime(String Showtime) {
        this.Showtime = Showtime;
    }

    public void setTheaterNumber(int TheaterNumber) {
        this.TheaterNumber = TheaterNumber;
    }

}
