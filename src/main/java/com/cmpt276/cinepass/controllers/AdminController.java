package com.cmpt276.cinepass.controllers;

import com.cmpt276.cinepass.models.*;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authorization.method.AuthorizeReturnObject;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@Controller
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private ConcertRepository concertRepository;

    @Autowired
    private SportRepository sportRepository;

    @Autowired
    Logic logic;


    @GetMapping("admin/showMovies")
    public String getMethodName(Model model, HttpSession session) {
        System.out.println("here");
        if(logic.isAdmin(session)){
            List<Movie> movies = movieRepository.findLatestMovies(); 
            model.addAttribute("movies" , movies);

            return "Admin/AdminMovies";
        }
        else{
            return "ErrorPage/401";
        }
    }
    
    @PostMapping("/admin/delete/movie/{name}")
    public String deleteMovie(@PathVariable("name") String name, HttpServletResponse response, Model model) {

        System.out.println("deletting a movie");

        Movie movie = movieRepository.findByName(name).get(0); // get the first movie with the name

        movieRepository.delete(movie);

        response.setStatus(200);

        return "redirect:/admin/showMovies";
        
    }

    @GetMapping("admin/showConcerts")
    public String getConcerts(Model model, HttpSession session) {
        System.out.println("here");
        if(logic.isAdmin(session)){
            System.out.println("accessing admin concert page");
            List<Concert> concerts = concertRepository.findLatestConcerts(); 
            model.addAttribute("concerts" , concerts);
            return "Admin/AdminConcerts";

        }
        else{
            return "ErrorPage/401";
        }

    
    }

    @PostMapping("/admin/delete/concert/{name}")
    public String deleteConcert(@PathVariable("name") String name, HttpServletResponse response, Model model) {
        // the name is always going to exist hence we can use get(0) to get the first concert with the name
        // hence there is technically no need to verify
        System.out.println("deletting a concert");

        Concert concert = concertRepository.findByName(name).get(0); // get the concert with the same name

        concertRepository.delete(concert);

        response.setStatus(200);

        return "redirect:/admin/showConcerts";
        
    }

    @GetMapping("admin/showSports")
    public String getAllSports(Model model, HttpSession session) {
        System.out.println("here");
        if(logic.isAdmin(session)){
            List<Sport> sports = sportRepository.findAll();  
            model.addAttribute("sports" , sports);

            return "Admin/AdminSports";
        }
        else{
            return "ErrorPage/401";
        }
    }
    
    @PostMapping("/admin/delete/sport/{name}")
    public String deleteSport(@PathVariable("name") String name, HttpServletResponse response, Model model) {

        System.out.println("deletting a sport");

        Sport sport = sportRepository.findByName(name).get(0); // get the first movie with the name

        sportRepository.delete(sport);

        response.setStatus(200);

        return "redirect:/admin/showSports";
        
    }



    // This is the endpoint for viewing all the users for admin.
    @GetMapping("/adminAuth")
    public String getMethodName(HttpSession session) {
        if(logic.isAdmin(session)){
            System.out.println("Admin Auth");
            return "users/adminAuth";
        }
        else{
            return "ErrorPage/401";
        }
    }


    @PostMapping("/adminAuth")
    public String postMethodAdminAuth(@RequestParam Map<String, String> admin,HttpServletResponse response, Model model) {
        System.out.println("Post mapping admin auth");
        String username = admin.get("username");
        String password = admin.get("password");

        if(username.equals("admin") && password.equals("admin")){
            System.out.println("authenticated");
            response.setStatus(200);
            System.out.println("Getting all the users");
        List<User> users = userRepository.findAll(); // Get all the users from the database.
        model.addAttribute("us", users);

        return"users/showAll"; 
            
        }
        else{
            System.out.println("not authenticated");
            response.setStatus(401);
            return "/ErrorPage/404.html";
        }
    }








}

