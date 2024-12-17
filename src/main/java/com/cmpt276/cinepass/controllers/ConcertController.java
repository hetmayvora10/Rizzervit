package com.cmpt276.cinepass.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.cmpt276.cinepass.models.*;
import java.io.IOException;
import java.util.List;

import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.border.Border;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.property.TextAlignment;
import com.itextpdf.layout.property.UnitValue;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.itextpdf.kernel.color.Color;
import com.itextpdf.kernel.color.DeviceRgb;
import com.itextpdf.layout.element.Image;
import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;

@Controller
public class ConcertController {
    
    @Autowired
    private ConcertRepository concertRepo;

    @Autowired
    private BookingRepository bookingRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private EmailController mailSender;

    @Autowired
    private Logic logic;

    private String userEmail;
    private String concertName;
    private int money;
    private String seats;
    private int quantity;


    
    
    public int getMoney() {
        return money;
    }

    public void setMoney(int money) {
        this.money = money;
    }

    public String getSeats() {
        return seats;
    }

    public void setSeats(String seats) {
        this.seats = seats;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getConcertName() {
        return concertName;
    }

    public void setConcertName(String concertName) {
        this.concertName = concertName;
    }

    @GetMapping("/concerts/showAll")
    public String getAllConcerts(Model model) {
        System.out.println("Getting all the concerts");
        List<Concert> concerts = concertRepo.findAll(); // Get all the concerts from the database.

        model.addAttribute("co", concerts);

        return "Concerts/showAll";
        // calls the template for showing all the concerts
    }
    
    @PostMapping("/concerts/add")
    public String addConcert(@RequestParam Map<String, String> newConcert, HttpServletResponse response, Model model) {
        System.out.println("Adding a new concert");
        String name = newConcert.get("name");
        String date = newConcert.get("date");
        String time = newConcert.get("time");
        String location = newConcert.get("concertLocation");
        String description = newConcert.get("description");
        String posterImageurl = newConcert.get("posterImageurl");
        int rating = Integer.parseInt(newConcert.get("rating"));
        String hoardingImageUrl = newConcert.get("hoardingImageUrl");
        String theater=newConcert.get("concertLocationTheater");
        String concertType=newConcert.get("concertType");

        // Save the new concert to the database.
        concertRepo.save(new Concert(name, date, time, location, description, posterImageurl, rating, hoardingImageUrl,theater,concertType));
        response.setStatus(201);
        System.out.println("Concert added");
        model.addAttribute("errorMessage", "Concert added successfully.");

        return "redirect:/home";
    }

    @GetMapping("/concerts/{name}")
    public String getConcertDetailsByName(@PathVariable("name") String name, Model model) {
        List<Concert> concertList = concertRepo.findByName(name);
        // If concert not found, return an error page or a 404 response
        if (concertList.isEmpty()) {
            System.out.println("Concert not found: " + name);
            return "ErrorPage/404.html";  
        }
        // Assuming the concert name is unique, get the first result
        Concert concert = concertList.get(0);
        System.out.println("Concert found: " + concert.getName());
        model.addAttribute("concert", concert);

        return "Concerts/ConcertDetails.html";  // Render the concert details page

    }

    @PostMapping("/search/concert")
    public String searchConcert(@RequestParam("query") String query, Model model) {
        System.out.println("Searching for concert");
        List<Concert> concertList = logic.getConcerts(concertRepo.findAll(), query);
        if(concertList.isEmpty()){
            return "/Concerts/NoConcertFound.html";
        }
        else{
            Concert concert = concertList.get(0);
            if(concertList.size() > 1){
                model.addAttribute("co", concertList);
                return "Concerts/showAll.html";
            }
            else{
                model.addAttribute("concert", concert);
                return "Concerts/ConcertDetails.html";
            }
        }
    }



    // Saving the concert booking to the user

    @PostMapping("/concerts/{name}")
    public String orderingConcert(@PathVariable("name") String concertName, @RequestParam Map<String, String> booking, HttpServletResponse response, Model model, HttpSession session, RedirectAttributes redirectAttributes){
        // Get the info from the page.
        System.out.println("In post mapping");
        String userEmail = (String) session.getAttribute("loggedInUser");
        // if the user is not logged in, return the log in page for the user to log in first. make some animations maybe
        // redirecting to a page that would redirect to the login page 
        // name =  needToLogin.html | can use this to redirect the user whenever log in is necessary 

        if(userEmail == null){
            return "/HomePage/needToLogin.html";
            // page is simply returned so no need to check anything
        }
        else{
            System.out.println("you are logged in");
            System.out.println("user email = " + userEmail);
            // will remove this. just for confirmation rn 
        }
        
        // Get the info from the page.
        int userId = userRepo.findByEmail(userEmail).get(0).getUid();
        List<Concert> concertList = concertRepo.findByName(concertName);
        Concert concert = concertList.get(0);
        // Movie bookedMovie = new Movie(concertList.get(0).getName(), concertList.get(0).getDate(), concertList.get(0).getRating(), concertList.get(0).getImageurl(), "Concert", 0, "N/A", "N/A", concertList.get(0).getDescription(), "N/A", concertList.get(0).getTrailerurl());
        int concertID = concertList.get(0).getUid();
        String seats = booking.get("seats");
        int quantity = Integer.parseInt(booking.get("quantity")); 
        String theater=booking.get("theater");

        // Save the new order to the database.
        bookingRepo.save(new Booking(null, userId, null,concertID , "Vancouver", quantity, concert.getDate(), String.valueOf(concert.getTime()), seats,theater));

        // send a comfirmation email to the user

        mailSender.sendBookingConfirmationEmail(userEmail, concertName, concert.getDate(), String.valueOf(concert.getTime()), seats);

        int ticketCost = 20;
        int totalCost = quantity * ticketCost;

        setUserEmail(userEmail);
        setConcertName(concertName);
        setQuantity(quantity);
        setSeats(seats);
        setMoney(totalCost);


        // Add attributes for the ticket download page
        redirectAttributes.addFlashAttribute("concertName", concertName);
        redirectAttributes.addFlashAttribute("quantity", quantity);
        redirectAttributes.addFlashAttribute("seats", seats);
        redirectAttributes.addFlashAttribute("totalCost", totalCost);

        // Redirect to the ticket download page
        return "/Concerts/TicketDownload.html";
    }

    @GetMapping("/concerts/ticket")
    public void downloadTicket(HttpServletResponse response) throws IOException {
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=ticket.pdf");

        PdfWriter writer = new PdfWriter(response.getOutputStream());
        PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = new Document(pdfDoc);

        // Add background color
        Color backgroundColor = new DeviceRgb(255, 255, 204); // Light yellow background
        document.setBackgroundColor(backgroundColor);

        // Add an image
        String imageUrl = "src/main/resources/static/img/theaterbackground.png"; // Replace with your image URL
        ImageData data = ImageDataFactory.create(imageUrl);
        Image img = new Image(data);
        img.setWidth(UnitValue.createPercentValue(100));
        img.setHeight(300f); // Adjust the height value as needed
        document.add(img);

    

        // Add ticket details
        document.add(new Paragraph("Concert Ticket"));
        document.add(new Paragraph("Thank you for booking a concert with us!"));
        document.add(new Paragraph("Concert Name: " + getConcertName()));
        document.add(new Paragraph("User Email: " + getUserEmail()));
        document.add(new Paragraph("Quantity: " + getQuantity()));
        document.add(new Paragraph("Seats: " + getSeats()));
        document.add(new Paragraph("Total Cost: " + getMoney()));

        document.close();
    }
    
}

    

    







