package com.cmpt276.cinepass.controllers;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class EmailController {

    private final JavaMailSender mailSender;
    private final String EMAIL_ID = "rizzervit@gmail.com";

    public EmailController(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    // This method sends an email to the user
    @RequestMapping("/send-email")
    public String sendEmail() {

        try{
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("rizzervit@gmail.com");

            message.setTo("ragicandy935@gmail.com"); // will change this 

            message.setSubject("test from email sender");
            message.setText("test email from the email sender");

            mailSender.send(message);
            
            return "success";
        }
        catch(Exception e){
            return "error";
        }
    }

    public void sendWelcomeEmail(String to){
        try{
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(EMAIL_ID);
            message.setTo(to);

            message.setSubject("Welcome to RizzervIt");
            message.setText("Thank you for signing up with RizzervIt. We are excited to have you on board!");

            mailSender.send(message);
        }
        catch(Exception e){
            System.out.println("Error sending email");
        }
    }

    public void sendBookingConfirmationEmail(String to, String movieName, String date, String time, String seats){
        try{
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(EMAIL_ID);
            message.setTo(to);

            message.setSubject("Booking Confirmation");
            message.setText("Thank you for booking with RizzervIt. Your booking for " + movieName + " on " + date + " at " + time + " has been confirmed. Your seats are: " + seats);

            mailSender.send(message);

        }
        catch(Exception e){
            System.out.println("Error sending email");
        }
    }

    public void sendContactUsEmail(String name, String fromEmail, String phone, String message){


        try{

            System.out.println("Sending email to: " + EMAIL_ID);
            SimpleMailMessage emailMessage = new SimpleMailMessage();
            emailMessage.setFrom(EMAIL_ID);
            emailMessage.setTo(EMAIL_ID);

            emailMessage.setSubject("Contact Us Message from " + name + " contact number: " + phone + " email: " + fromEmail);
            emailMessage.setText(message);

            mailSender.send(emailMessage);
        }

        catch(Exception e){
            System.out.println("Error sending email");
        }
    }

    public void sendSportsBookingConfirmationEmail(String to, String sportName, String team1, String team2, String date, String time, String seats){
        try{
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(EMAIL_ID);
            message.setTo(to);

            message.setSubject("Booking Confirmation");
            message.setText("Thank you for booking with RizzervIt. Your booking for " + sportName + " between " + team1 + " and " + team2 + " on " + date + " at " + time + " has been confirmed. Your seats are: " + seats);

            mailSender.send(message);

        }
        catch(Exception e){
            System.out.println("Error sending email");
        }
    }
}
