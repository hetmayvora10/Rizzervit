package com.cmpt276.cinepass.controllers;

import java.io.IOException;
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
import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.color.Color;
import com.itextpdf.kernel.color.DeviceRgb;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.property.UnitValue;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@Controller
public class SportController {


    @Autowired
    private SportRepository sportRepo;

    @Autowired
    private BookingRepository bookingRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private Logic logic;

    @Autowired
    private EmailController mailSender;


    private String userEmail;
    private String sportName;
    private int money;
    private String seats;
    private int quantity;
    


    
     public String getUserEmail() {
        return userEmail;
    }


    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }


    public String getSportName() {
        return sportName;
    }


    public void setSportName(String sportName) {
        this.sportName = sportName;
    }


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


    // This is the endpoint for viewing all the sports.
     @GetMapping("/sports/showAll")
     public String getLatestSports(Model model){
         System.out.println("Getting all the sports");

         List<Sport> sports = sportRepo.findAll(); // Get all the sports from the database.
         System.out.println(sports.get(0).getName());
         model.addAttribute("sp", sports);
 
         return "sports/showAll"; 
     }

         // This is the endpoint for searching for a movie.
    @PostMapping("/search/Sport")
    public String searchForAsport(@RequestParam ("query") String query, Model model) {
        System.out.println("sport search");
        List<Sport> sportList = logic.getSports(sportRepo.findAll(), query); // need to change this so that multiple movies can be shown for the same result
        // if avengers is searched for then avengers 1,2,3,4 can be shown -  eg
        if(sportList.isEmpty()){
            return "/sports/NoSportFound.html";
        }
        else{
            Sport sport = sportList.get(0); // getting the first movie for now, will send the model using the addAttribute 
            if(sportList.size() > 1){
                model.addAttribute("sp", sportList);
                return "sports/showAll.html";
            }
            else{
                model.addAttribute("sport", sport);
                return "sports/SportDetails.html";
            }
        }
    }




 // This is the endpoint for adding a sport.
 @PostMapping("/sports/add") 
 public String addsport(@RequestParam Map<String, String> newsport, HttpServletResponse response, Model model) {

     System.out.println("adding sports");

     String newName = newsport.get("sportname");
     String newteam1 = newsport.get("team1");
     String newteam2 = newsport.get("team2");
     String newlogo = newsport.get("imageurl");
     String newDate = newsport.get("date");
     String newTime = newsport.get("time");
     String newLocation = newsport.get("sportlocation");
     String theater=newsport.get("sportlocation");
     String sportHoarding=newsport.get("sporthoarding");
     String sportdescription=newsport.get("sportdescription");

     // Save the new movie to the database.
     sportRepo.save(new Sport(newName, newDate, newlogo, newTime, newteam1, newteam2, newLocation,theater,sportHoarding,sportdescription));
     response.setStatus(201);
     System.out.println("sport added");
     model.addAttribute("errorMessage", "sport added successfully.");

     return "sports/addedSport";
 }


 // This is the endpoint for showing details of a sport
 @GetMapping("/sports/{description}")
 public String getSportDetailsByName(@PathVariable("description") String description, Model model) {
     List<Sport> sportList = sportRepo.findByDescription(description);

     // If sport not found, return an error page or a 404 response
     if (sportList.isEmpty()) {
         System.out.println("sport not found");
         return "ErrorPage/404.html";  
     }
     // Assuming the sport id is unique, get the first result
     Sport sport = sportList.get(0);
     System.out.println("sport found: " + sport.getName());
     model.addAttribute("sport", sport);

     return "sports/SportDetails.html";  // Render the movie details page

 }


 // This is the endpoint for booking tickets.
 @PostMapping("/sports/{id}")
 public String orderingsport(@PathVariable("id") int sportId, @RequestParam Map<String, String> booking, HttpServletResponse response, Model model, HttpSession session, RedirectAttributes redirectAttributes){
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
     List<Sport> sportList = sportRepo.findByUid(sportId);
     String seats = booking.get("seats");
     int quantity = Integer.parseInt(booking.get("quantity"));
     String theater=booking.get("theater");

     Sport sport = sportList.get(0);

     // Save the new order to the database.
     bookingRepo.save(new Booking(null, userId, sportId, null, sportList.get(0).getLocation(), quantity, sportList.get(0).getDate(), sportList.get(0).getTime(), seats,theater));

     // send a comfirmation email to the user

     mailSender.sendSportsBookingConfirmationEmail(userEmail, sport.getName(), sport.getTeam1(), sport.getTeam2(), sport.getDate(), sport.getTime(), seats);

     int ticketCost = 20;
     int totalCost = quantity * ticketCost;


        setMoney(quantity * 20); // 10 is the price of the ticket
        setUserEmail(userEmail);
        setSportName(sport.getName());
        setQuantity(quantity);
        setSeats(seats);

        redirectAttributes.addFlashAttribute("sportName", sportName);
        redirectAttributes.addFlashAttribute("quantity", quantity);
        redirectAttributes.addFlashAttribute("seats", seats);
        redirectAttributes.addFlashAttribute("totalCost", totalCost);
        redirectAttributes.addFlashAttribute("userName", getUserEmail());


     // send email finished

     // Update the movie's page.
     response.setStatus(201);
     System.out.println("Order added");
     redirectAttributes.addFlashAttribute("movie", sportList.get(0));
     redirectAttributes.addFlashAttribute("errorMessage", "Order added successfully.");

     return "/Sports/TicketDownload.html";
 }


 @GetMapping("/sports/ticket")
 public void downloadTicket(HttpServletResponse response) throws IOException {
     response.setContentType("application/pdf");
     response.setHeader("Content-Disposition", "attachment; filename=ticket.pdf");

     PdfWriter writer = new PdfWriter(response.getOutputStream());
     PdfDocument pdfDoc = new PdfDocument(writer);
     Document document = new Document(pdfDoc);
     

     System.out.println("Downloading ticket");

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
     document.add(new Paragraph("Sport Ticket"));
     document.add(new Paragraph("Thank you for booking a sport with us!"));
     document.add(new Paragraph("Sport Name: " + getSportName()));
     document.add(new Paragraph("User Name: " + getUserEmail()));
     document.add(new Paragraph("Quantity: " + getQuantity()));
     document.add(new Paragraph("Seats: " + getSeats()));
     document.add(new Paragraph("Total Cost: $" + getMoney()));

     document.close();
 }



    


}
