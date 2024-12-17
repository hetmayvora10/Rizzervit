package com.cmpt276.cinepass.controllers;

import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class CustomErrorController implements ErrorController {

    @RequestMapping("/error")
    public String handleError(HttpServletRequest request, HttpServletResponse response) {
        int statusCode = response.getStatus();
        switch (statusCode) {
            case 400:
                return "ErrorPage/400";
            case 401:
                return "ErrorPage/401";
            case 402:
                return "ErrorPage/402";
            case 403:
                return "ErrorPage/403";
            case 404:
                return "ErrorPage/404";
            case 405:
                return "ErrorPage/405";
            case 500:
                return "ErrorPage/500";

            default:
                return "ErrorPage/404";
        }
    }

}