package com.cmpt276.cinepass.controllers;

import java.io.IOException;
// import java.lang.reflect.Array;
import java.util.List;
// import java.util.ArrayList;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
// import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.cmpt276.cinepass.Service.UserService;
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
import jakarta.transaction.Transactional;







// This class is the controller. It is responsible for handling the requests and responses.
@Controller
public class MovieController {


    // These are the repositories for the different classes.
    @Autowired
    private MovieRepository movieRepo;
    
    @Autowired
    private UserRepository userRepo;

    @Autowired
    private BookingRepository bookingRepo;


    @Autowired
    private EmailController mailSender;

    @Autowired
    private theaterRepositry theaterRepo;

    @Autowired
    private Logic logic;

    @Autowired
    private UserService userService = new UserService(); // will use this to save the user to the database. also encrypt the password.

    private String userEmail;
    private String movieName;
    private int money;
    private String seats;
    private int quantity;
    private String theaterName;
    private String date;


    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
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

    public void setTheaterName(String theaterName) {
        this.theaterName = theaterName;
    }

    public String getTheaterName() {
        return theaterName;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDate() {
        return date;
    }


    // This is the endpoint for viewing all the movies.
    @GetMapping("/movies/showAll") 
    public String getLatestMovies(Model model){
        System.out.println("Getting all the movies");
        List<Movie> movies = movieRepo.findAll(); // Get all the movies from the database.
        model.addAttribute("mo", movies);

        List<Movie> actionMovie = movieRepo.findActionMovies(); // gets all the action movies from the movieRepo that gets from the database
        model.addAttribute("ac", actionMovie);

        return"movies/showAll";
    }


    


    // This is the endpoint for viewing the home page.
    // @GetMapping("/home")
    // public String getLatestHomeMovies(Model model, HttpSession session){
    //     System.out.println("prepare home page");

    //     // Fetch all movies sorted by release date
    //     List<Movie> movies = movieRepo.findLatestMovies(); 
    //     List<Movie> latestMovies = movies.subList(0, Math.min(5, movies.size()));
    //     model.addAttribute("mo", latestMovies);

    //     // Fetch all movies sorted by rating
    //     List<Movie> Movies = movieRepo.findTopRatedMovies();
    //     List<Movie> topRatedMovies = Movies.subList(0, Math.min(5, movies.size())); // why is M big :(((((((
    //     model.addAttribute("topRated", topRatedMovies);


    //      List<theater> theaters=theaterRepo.findTheaters();
    //      model.addAttribute("th", theaters);

    //     String userEmail = (String) session.getAttribute("loggedInUser");
    //     if(userEmail != null){

    //         if(userEmail.equals("admin@gmail.com"))
    //         {
    //             model.addAttribute("isAdmin", true);
    //         }

            
    //         model.addAttribute("emailUsername", userEmail.substring(0, userEmail.indexOf('@')));
    //     }else{
    //         model.addAttribute("emailUsername", userEmail);
    //     }

    //     return"HomePage/home"; 
    // }


    // This is the endpoint for adding a movie.
    @PostMapping("/movies/add") 
    public String postMethodName(@RequestParam Map<String, String> newMovie, HttpServletResponse response, Model model) {

        System.out.println("adding movie");
        String newName = newMovie.get("name");
        String newDate = newMovie.get("date");
        double newRating = Integer.parseInt(newMovie.get("rating"));
        String newImageurl = newMovie.get("imageurl");
        String newGenre = newMovie.get("genre");
        int newTime = Integer.parseInt(newMovie.get("time"));
        String newDirector = newMovie.get("director");
        String newActors = newMovie.get("actors");
        String newDescription = newMovie.get("description");
        String newLang = newMovie.get("lang");
        String newTrailer = newMovie.get("trailer");
        // Save the new movie to the database.
        movieRepo.save(new Movie(newName, newDate, newRating, newImageurl, newGenre, newTime, newDirector, newActors, newDescription, newLang, newTrailer));    
        response.setStatus(201);
        System.out.println("movie added");
        model.addAttribute("errorMessage", "Movie added successfully.");

        return "movies/addedMovie";
    }



    // This is the endpoint for showing details of a movie.
    @GetMapping("/movies/{name}")
    public String getMovieDetailsByName(@PathVariable("name") String name, Model model) {
        List<Movie> movieList = movieRepo.findByName(name);
        // If movie not found, return an error page or a 404 response
        if (movieList.isEmpty()) {
            System.out.println("Movie not found: " + name);
            return "ErrorPage/404.html";  
        }
        // Assuming the movie name is unique, get the first result
        Movie movie = movieList.get(0);
        System.out.println("Movie found: " + movie.getName());
        model.addAttribute("movie", movie);

        return "movies/MovieDetails.html";  // Render the movie details page

    }


    // This is the endpoint for booking tickets.
    @PostMapping("/movies/{name}")
    public String ordering(@PathVariable("name") String moviename, @RequestParam Map<String, String> booking, HttpServletResponse response, Model model, HttpSession session, RedirectAttributes redirectAttributes){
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
        List<Movie> movieList = movieRepo.findByName(moviename);
        int movieId = movieList.get(0).getUid();
        String time = booking.get("time");
        String date = booking.get("date");
        String seats = booking.get("seats");
        String location = booking.get("location");
        int quantity = Integer.parseInt(booking.get("quantity"));
        String theater=booking.get("theater");

        if(moviename != null || date != null || time != null || seats != null || location != null || quantity != 0 || theater != null){
            
            // Save the new order to the database.
            bookingRepo.save(new Booking(movieId, userId, null, null, location, quantity, date, time, seats,theater));

            // send a comfirmation email to the user

            mailSender.sendBookingConfirmationEmail(userEmail, moviename, date, time, seats);
        }


        int ticketCost = 20;
        int totalCost = quantity * ticketCost;

        setUserEmail(userEmail);
        setMovieName(moviename);
        setMoney(totalCost);
        setSeats(seats);
        setQuantity(quantity);
        setTheaterName(theater);
        setDate(date);


        // send email finished

        // Update the movie's page.
        response.setStatus(201);
        System.out.println("Order added");
        redirectAttributes.addFlashAttribute("movie", movieList.get(0));
        redirectAttributes.addFlashAttribute("errorMessage", "Order added successfully.");

        redirectAttributes.addFlashAttribute("movieName", moviename);
        redirectAttributes.addFlashAttribute("quantity", quantity);
        redirectAttributes.addFlashAttribute("seats", seats);
        redirectAttributes.addFlashAttribute("totalCost", totalCost);
        

        return "/movies/TicketDownload.html";
    }

    // endpoint for viewing the concert details



    // This is the endpoint for searching for a movie.
    @PostMapping("/search/movie")
    public String postMethodName(@RequestParam ("query") String query, Model model) {
        System.out.println("movie search");
        List<Movie> movieList = logic.getMovies(movieRepo.findAll(), query); // need to change this so that multiple movies can be shown for the same result
        // if avengers is searched for then avengers 1,2,3,4 can be shown -  eg
        if(movieList.isEmpty()){
            return "/movies/NoMovieFound.html";
        }
        else{
            // getting the first movie for now, will send the model using the addAttribute 

            //System.out.println("name = " + movie.getName());

            if(movieList.size() > 1){
                model.addAttribute("mo", movieList);
                return "movies/showAll.html";
            }
            else{
                Movie movie1 = movieList.get(0); // need to fix this logic. if writing typo and size 1 then wrong movie shown.
                model.addAttribute("movie", movie1);
                return "/movies/MovieDetails.html";
            }

        }
    }


    // @PostMapping("/contact")
    // public String contactUs(
    //     @RequestParam("name") String name,
    //     @RequestParam("email") String email,
    //     @RequestParam("phone") String phone,
    //     @RequestParam("message") String message, RedirectAttributes redirectAttributes) {
    //         System.out.println("Contact us");

    //     mailSender.sendContactUsEmail(name, email, phone, message);
    //     return "redirect:/home";
    // }

    // @GetMapping("/")
    // public String getHome() {
    //     System.out.println("ok");
    //     return "redirect:/home";
    // }

    @PostMapping("/theaters/add")
    public String addTheater(
        @RequestParam("theatername") String name,
        @RequestParam("theatercity") String city,
        @RequestParam("theaterlocation") String location,
        @RequestParam("theatertags") String tags,
        @RequestParam("theaterimageurl") String imageURL,
        HttpServletResponse response,
        Model model) {

            // Save the new theater
            theaterRepo.save(new theater(name, location, city, tags, imageURL));
            response.setStatus(201);
            model.addAttribute("successMessage", "Theater added successfully");

            // Redirect or return a success view
            return "redirect:/home"; // Adjust the path as needed for your view
        }

    @GetMapping("/movies/ticket")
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
        document.add(new Paragraph("Movie Ticket"));
        document.add(new Paragraph("Thank you for booking a movie with us!"));
        document.add(new Paragraph("Concert Name: " + getMovieName()));
        document.add(new Paragraph("Theater Name: " + getTheaterName()));
        document.add(new Paragraph("Date: " + getDate()));
        document.add(new Paragraph("User Email: " + getUserEmail()));
        document.add(new Paragraph("Quantity: " + getQuantity()));
        document.add(new Paragraph("Seats: " + getSeats()));
        document.add(new Paragraph("Total Cost: " + getMoney()));

        document.close();
    }

        // @GetMapping("/home/Tickets")
        // public String getMethodName(Model model) {

        //     @Query("")
        //     List<>

            
        // }
    

}


    //* Implement the logout functionality. 
    //* Implement the functionality for the user to view their profile.
    //* Implement the functionality for the user to order tickets.
    //* Implement the functionality for the user to view their orders.
    // Future work: Implement the functionality for the user to cancel their orders.

    // make a custom error page for 404 errors with amazing animations