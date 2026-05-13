/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.Date;

/**
 *
 * @author talha
 */
public class Movies {

    private int MovieID;
    private String Title;
    private String Genre;
    private int Duration;
    private Date ReleaseDate;
    private double Rating;
    private String Discription;

    public Movies(int MovieID, String Title, String Genre, int Duration, Date ReleaseDate, double Rating, String Discription) {
        this.MovieID = MovieID;
        this.Title = Title;
        this.Genre = Genre;
        this.Duration = Duration;
        this.ReleaseDate = ReleaseDate;
        this.Rating = Rating;
        this.Discription = Discription;
    }

    public int getMovieID() {
        return MovieID;
    }

    public String getTitle() {
        return Title;
    }

    public String getGenre() {
        return Genre;
    }

    public int getDuration() {
        return Duration;
    }

    public Date getReleaseDate() {
        return ReleaseDate;
    }

    public double getRating() {
        return Rating;
    }

    public String getDiscription() {
        return Discription;
    }

    public void setMovieID(int MovieID) {
        this.MovieID = MovieID;
    }

    public void setTitle(String Title) {
        this.Title = Title;
    }

    public void setGenre(String Genre) {
        this.Genre = Genre;
    }

    public void setDuration(int Duration) {
        this.Duration = Duration;
    }

    public void setReleaseDate(Date ReleaseDate) {
        this.ReleaseDate = ReleaseDate;
    }

    public void setRating(double Rating) {
        this.Rating = Rating;
    }

    public void setDiscription(String Discription) {
        this.Discription = Discription;
    }

}
