package com.cmpt276.cinepass.controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cmpt276.cinepass.models.*;

import jakarta.servlet.http.HttpSession;

@Component
public class Logic {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private ConcertRepository concertRepository;

    @Autowired
    private SportRepository sportRepository;


    public List<Movie> getMovies(List<Movie> movieList, String query){
        // MAKE SURE THE MOVIELIST IS NOT EMPTY 
        List<Movie> possibleMovies = new ArrayList<>();
        for(Movie movie : movieList){
            if(movie.getName().toLowerCase().contains(query.toLowerCase())){
                System.out.println("Movie found: " + movie.getName());
                possibleMovies.add(movie);
            }
        }

        return possibleMovies;

    }

    public List<Concert> getConcerts(List<Concert> concertList, String query){
        // MAKE SURE THE MOVIELIST IS NOT EMPTY 
        List<Concert> possibleConcerts = new ArrayList<>();
        for(Concert concert : concertList){
            if(concert.getName().toLowerCase().contains(query.toLowerCase())){
                System.out.println("Concert found: " + concert.getName());
                possibleConcerts.add(concert);
            }
        }

        return possibleConcerts;

    }

    public List<Sport> getSports(List<Sport> sportList, String query){
        // MAKE SURE THE MOVIELIST IS NOT EMPTY 
        List<Sport> possibleSports = new ArrayList<>();
        System.out.println("here");
        for(Sport sport : sportList){
            if(sport.getDescription().toLowerCase().contains(query.toLowerCase())){
                System.out.println("Sport found: " + sport.getName());
                possibleSports.add(sport);
            }
        }

        return possibleSports;

    }


    public boolean isAdmin(HttpSession session) {
        String mail = (String) session.getAttribute("loggedInUser");
        if (mail != null) {
            User user = userRepository.findByEmail(mail).get(0);
            if(user.getEmail().equals("admin@gmail.com")){
                return true;
            }
        }
        return false;
    }

    public Map<Integer , String>  getMovie_idName(){
        Map<Integer , String> idName = new HashMap<>();
        for(Movie movie : movieRepository.findAll()){
            idName.put(movie.getUid(), movie.getName());
        }
        return idName;
    }

    public Map<Integer , String>  getConcert_idName(){
        Map<Integer , String> idName = new HashMap<>();
        for(Concert concert : concertRepository.findAll()){
            idName.put(concert.getUid(), concert.getName());
        }
        return idName;
    }


    public Map<Integer , String>  getSport_idName(){
        Map<Integer , String> idName = new HashMap<>();
        for(Sport sport : sportRepository.findAll()){
            idName.put(sport.getUid(), sport.getName());
        }
        return idName;
    }
    
}
