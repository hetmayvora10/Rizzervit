package com.cmpt276.cinepass.models;

import jakarta.persistence.*;


@Entity
@Table(name = "Concerts")
public class Concert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int uid; // represents the id of the concert
    private String name; // represents the name of the concert
    private String date; // represents the date of the concert
    private String time; // represents the time of the concert
    private String location; // represents the location of the concert
    private String description; // represents the description of the concert
    private String imageurl; // represents the image of the concert
    private int rating; // represents the rating of the concert
    private String trailerurl;// represents the trailer of the concert
    private String theater;
    private String concertType;



    public String getTheater() {
        return theater;
    }

    public void setTheater(String theater) {
        this.theater = theater;
    }

    public String getConcertType() {
        return concertType;
    }

    public void setConcertType(String concertType) {
        this.concertType = concertType;
    }

    public Concert() {
    }

    public Concert(String name, String date, String time, String location, String description, String imageurl, int rating, String trailerurl,String theater, String concertType) {
        this.name = name;
        this.date = date;
        this.time = time;
        this.location = location;
        this.description = description;
        this.imageurl = imageurl;
        this.rating = rating;
        this.theater=theater;
        this.trailerurl = trailerurl;
        this.concertType=concertType;
    }

    public int getUid() {
        return uid;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageurl() {
        return imageurl;
    }

    public void setImageurl(String imageurl) {
        this.imageurl = imageurl;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getTrailerurl() {
        return trailerurl;
    }

    public void setTrailerurl(String trailerurl) {
        this.trailerurl = trailerurl;
    }

    
}
