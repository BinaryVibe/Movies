/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author talha
 */
public class Theaters {

    private int TheaterID;
    private int TheaterNumber;
    private int TotalSeats;

    public Theaters(int TheaterID, int TheaterNumber, int TotalSeats) {
        this.TheaterID = TheaterID;
        this.TheaterNumber = TheaterNumber;
        this.TotalSeats = TotalSeats;
    }

    public int getTheaterID() {
        return TheaterID;
    }

    public int getTheaterNumber() {
        return TheaterNumber;
    }

    public int getTotalSeats() {
        return TotalSeats;
    }

    public void setTheaterID(int TheaterID) {
        this.TheaterID = TheaterID;
    }

    public void setTheaterNumber(int TheaterNumber) {
        this.TheaterNumber = TheaterNumber;
    }

    public void setTotalSeats(int TotalSeates) {
        this.TotalSeats = TotalSeates;
    }
    
    
}
