package com.cmpt276.cinepass.models;

import jakarta.persistence.*;


// This class represents the Movie entity in the database.
@Entity
@Table(name = "Movies")
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int uid; // represents the id of the movie
    private String name; // represents the name of the movie
    private String date; // represents the release date of the movie
    private double rating; // represents the rating of the movie out of 10
    private String imageurl; // represents the poster of the movie
    private String genre; // represents the genre of the movie
    private int time; // represents the run time of the movie (in mins)
    private String director; // represent the director of the movie
    private String actors; // some people that worked on the movie
    private String description; // a brief description of the movie
    private String lang; // the language of the movie
    private String trailer; // the trailer of the movie


    // Constructors
    public Movie() { 
    }


    public Movie(String name, String date, double rating, String imageurl, String genre, int time, String director,
            String actors, String description, String lang, String trailer) {
        this.name = name;
        this.date = date;
        this.rating = rating;
        this.imageurl = imageurl;
        this.genre = genre;
        this.time = time;
        this.director = director;
        this.actors = actors;
        this.description = description;
        this.lang = lang;
        this.trailer = trailer;
    }


    // Getters and Setters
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


    public double getRating() {
        return rating;
    }


    public void setRating(double rating) {
        this.rating = rating;
    }


    public String getImageurl() {
        return imageurl;
    }


    public void setImageurl(String imageurl) {
        this.imageurl = imageurl;
    }


    public String getGenre() {
        return genre;
    }


    public void setGenre(String genre) {
        this.genre = genre;
    }


    public int getTime() {
        return time;
    }


    public void setTime(int time) {
        this.time = time;
    }


    public String getDirector() {
        return director;
    }


    public void setDirector(String director) {
        this.director = director;
    }


    public String getActors() {
        return actors;
    }


    public void setActors(String actors) {
        this.actors = actors;
    }


    public String getDescription() {
        return description;
    }


    public void setDescription(String description) {
        this.description = description;
    }


    public String getLang() {
        return lang;
    }


    public void setLang(String lang) {
        this.lang = lang;
    }

    public void setTrailer(String trailer) {
        this.trailer = trailer;
    }

    public String getTrailer() {
        return trailer;
    }


}