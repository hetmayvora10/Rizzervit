package com.cmpt276.cinepass.models;

import jakarta.persistence.*;


// This class represents the Bookings entity in the database.
@Entity
@Table(name = "Bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bookingId; // represents the id of the booking
    private Integer movieId; // represents the id of the movie
    private Integer sportsId; // represents the id of the sports
    private Integer concertId; // represents the id of the concert
    private int userId; // represents the id of the booking
    private String place; // represents the place of the booking
    private String theater; // represents the theater 
    private int quantity; // represents the quantity of the booking
    private String bookDate;  // represents the date of the booking
    private String time; // represents the time of the booking
    private String seats; // represents the seats of the booking


    // Constructors
    public Booking() {
    }


    public Booking(Integer movieId, int userId, Integer sportsId, Integer concertId, String place, int quantity, String bookDate, String time, String seats,String theater) {
        this.movieId = (movieId == null) ? 0 : movieId;
        this.userId = userId;
        this.sportsId = sportsId;
        this.concertId = concertId;
        this.place = place;
        this.quantity = quantity;
        this.bookDate = bookDate;
        this.time = time;
        this.seats = seats;
        this.theater=theater;
    }


    // Getters and Setters
    public int getBookingId() {
        return bookingId;
    }


    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }


    public Integer getMovieId() {
        return movieId;
    }


    public void setMovieId(Integer movieId) {
        this.movieId = movieId;
    }


    public int getUserId() {
        return userId;
    }


    public void setUserId(int userId) {
        this.userId = userId;
    }


    public String getPlace() {
        return place;
    }


    public void setPlace(String place) {
        this.place = place;
    }


    public int getQuantity() {
        return quantity;
    }


    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }


    public String getBookDate() {
        return bookDate;
    }


    public void setBookDate(String bookDate) {
        this.bookDate = bookDate;
    }


    public String getSeats() {
        return seats;
    }


    public void setSeats(String seats) {
        this.seats = seats;
    }


    public String getTime() {
        return time;
    }


    public void setTime(String time) {
        this.time = time;
    }


    public Integer getSportsId() {
        return sportsId;
    }


    public void setSportsId(Integer sportsId) {
        this.sportsId = sportsId;
    }


    public Integer getConcertId() {
        return concertId;
    }


    public void setConcertId(Integer concertId) {
        this.concertId = concertId;
    }

    public String getTheater() {
        return theater;
    }


    public void setTheater(String theater) {
        this.theater = theater;
    }

}

