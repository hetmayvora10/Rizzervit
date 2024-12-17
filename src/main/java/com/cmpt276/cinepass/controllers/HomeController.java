package com.cmpt276.cinepass.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.cmpt276.cinepass.models.*;

import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {


    @Autowired
    private MovieRepository movieRepo;

    @Autowired
    private theaterRepositry theaterRepo;

    @Autowired
    private SportRepository sportRepo;

    @Autowired
    private ConcertRepository concertRepo;
    
        // This is the endpoint for viewing the home page.
    @GetMapping("/home")
    public String getLatestHomeMovies(Model model, HttpSession session){
        System.out.println("prepare home page");

        // Fetch all movies sorted by release date
        List<Movie> movies = movieRepo.findLatestMovies(); 
        List<Movie> latestMovies = movies.subList(0, Math.min(5, movies.size()));
        model.addAttribute("mo", latestMovies);

        // Fetch all movies sorted by rating
        List<Movie> Movies = movieRepo.findTopRatedMovies();
        List<Movie> topRatedMovies = Movies.subList(0, Math.min(5, movies.size())); // why is M big :(((((((
        model.addAttribute("topRated", topRatedMovies);


        List<theater> theaters=theaterRepo.findTheaters();
        model.addAttribute("th", theaters);

        // adding the concert to the home page
        List<Sport> sports = sportRepo.findLatestSports();
        List<Sport> latestSports = new ArrayList<>();
        for(Sport sport : sports){
            if(sport.getDescription().equals("Indian Cricket Team vs Australian Cricket Team")){
                latestSports.add(sport);
            }
        }
        model.addAttribute("sports", latestSports);


        // adding the concert to the home page
        List<Concert> concerts = concertRepo.findLatestConcerts();
        List<Concert> latestConcerts = concerts.subList(0, Math.min(5, concerts.size()));
        model.addAttribute("concerts", latestConcerts);


        String userEmail = (String) session.getAttribute("loggedInUser");
        if(userEmail != null){

            if(userEmail.equals("admin@gmail.com"))
            {
                model.addAttribute("isAdmin", true);
            }

            
            model.addAttribute("emailUsername", userEmail.substring(0, userEmail.indexOf('@')));
        }else{
            model.addAttribute("emailUsername", userEmail);
        }

        return"HomePage/home"; 
    }
}
