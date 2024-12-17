package com.cmpt276.cinepass.controllers;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.cmpt276.cinepass.models.*;

import jakarta.servlet.http.HttpServletResponse;

import java.util.List;
import java.util.Map;

@RestController
public class TheaterController {

    @Autowired
    theaterRepositry theaterRepo;


    @GetMapping("/theaters")
    public List<theater> getTheaters() {

        List<theater> theaterList=theaterRepo.findTheaters();
        return theaterList;
    }


    
    
}
