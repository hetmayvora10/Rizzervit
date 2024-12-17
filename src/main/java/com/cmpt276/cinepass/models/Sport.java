package com.cmpt276.cinepass.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Sports")
public class Sport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int uid; // represents the id of the sport
    private String eventName;
    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    private String name; // represents the name of the sport
    private String date; // represents the date of the sport
    private String logo; // represents the image of the sport
    private String time; // represents the time of the sport
    private String team1; // represents the first team
    private String team2; // represents the second team
    private String location; // represents the location of the sport
    private String theater;
    private String sportHoarding;
    private String description;

    public String getTheater() {
        return theater;
    }

    public void setTheater(String theater) {
        this.theater = theater;
    }

    public String getSportHoarding() {
        return sportHoarding;
    }

    public void setSportHoarding(String sportHoarding) {
        this.sportHoarding = sportHoarding;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // Constructors
    public Sport() {
    }

    public Sport(String name, String date, String logo, String time, String team1, String team2,
            String location,String theater,String sportHoarding,String description) {
        this.name = name;
        this.date = date;
        this.logo = logo;
        this.time = time;
        this.team1 = team1;
        this.team2 = team2;
        this.location = location;
        this.theater=theater;
        this.sportHoarding=sportHoarding;
        this.description=description;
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

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getTeam1() {
        return team1;
    }

    public void setTeam1(String team1) {
        this.team1 = team1;
    }

    public String getTeam2() {
        return team2;
    }

    public void setTeam2(String team2) {
        this.team2 = team2;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }


}

