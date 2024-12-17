package com.cmpt276.cinepass.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.cmpt276.cinepass.Service.UserService;
import com.cmpt276.cinepass.models.Booking;
import com.cmpt276.cinepass.models.BookingRepository;
import com.cmpt276.cinepass.models.User;
import com.cmpt276.cinepass.models.UserRepository;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;

@Controller 
public class UserController {


    @Autowired
    private Logic logic;

    @Autowired
    private EmailController mailSender;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private BookingRepository bookingRepo;

    @Autowired
    private UserService userService = new UserService(); // will use this to save the user to the database. also encrypt the password.


    // This is the endpoint for viewing all the orders.
    @GetMapping("/users/showAll")
    public String redirectToAdminAuth(HttpSession session) {
        if(logic.isAdmin(session)){
            return "users/adminAuth";
        }
        else{
            return "ErrorPage/401";
        }
    }

    @PostMapping("/users/add")
    public String addUser(@RequestParam Map<String, String> newuser, HttpServletResponse response, Model model){
        System.out.println("Adding a new user");
        String name = newuser.get("name");
        String email = newuser.get("email");
        String password = newuser.get("password");

        // sending an email to the user
        mailSender.sendWelcomeEmail(email);
        //send email finished

        userService.registerUserToDB(new User(name, email, password));
        // using the service to save the user to the database. also encrypts the password

        // Save the new user to the database.
        //userRepo.save(new User(name, email, password));
        response.setStatus(201);
        System.out.println("User added");
        model.addAttribute("errorMessage", "User added successfully.");
        return "users/addedUser.html"; 
    }

    @PostMapping("/login")
    public String login(@RequestParam Map<String, String> login, HttpServletResponse response, Model model, HttpSession session, RedirectAttributes redirectAttributes){
        System.out.println("Logging in");
        String email = login.get("email");
        List<User> user = userRepo.findByEmail(email); // Get the user from the database.
        System.out.println("User found: " + user.get(0).getEmail());

        // Check if the user exists.
        if(user.size() == 0){
            response.setStatus(404);
            System.out.println("User not found");
            model.addAttribute("errorMessage", "User not found, please try again.");

            return "HomePage/login.html"; // go back to the login page with an error message
        }
        // Check if the password is correct.
        // if(user.get(0).getPassword().equals(password)){
        if(userService.checkIfCorrectPassword(login.get("password"), user.get(0).getPassword())){
            response.setStatus(200);
            System.out.println("User logged in");

            // add the email username to the model and the session
            String emailUsername = email.substring(0, email.indexOf('@'));
            session.setAttribute("loggedInUser", user.get(0).getEmail()); 
            redirectAttributes.addFlashAttribute("emailUsername", emailUsername);

            return "redirect:/home"; // go to the home page with the user information
        }
        else{ // If the password is incorrect.
            response.setStatus(401);
            System.out.println("Incorrect password");
            System.out.println(login.get("password"));
            model.addAttribute("errorMessage", "Incorrect password, please try again.");

            return "HomePage/login.html"; // go back to the login page with an error message
        }
    }


    @GetMapping("/login")
    public String getLoginPage() {
        return "HomePage/login.html";
    }


    @GetMapping("/user/account") 
    public String getUserAccount(Model model, HttpSession session){
        System.out.println("prepare users account page");

        // Get the user from the session.
        String userEmail = (String) session.getAttribute("loggedInUser");

        // If the user is not logged in, return an error page or a 404 response
        if (userEmail == null) {
            return "/ErrorPage/404.html"; 
        }

        // Get the user's bookings.
        int userid = userRepo.findByEmail(userEmail).get(0).getUid();
        List<Booking> bookingsM = bookingRepo.findMovieBookings(userid);
        List<Booking> bookingsS = bookingRepo.findSportsBookings(userid);
        List<Booking> bookingsC = bookingRepo.findConcertBookings(userid);
        model.addAttribute("boM", bookingsM);
        model.addAttribute("boS", bookingsS);
        model.addAttribute("boC", bookingsC);
        model.addAttribute("UA", userRepo.findByEmail(userEmail).get(0));
        
        model.addAttribute("movieMap", logic.getMovie_idName());
        model.addAttribute("concertMap", logic.getConcert_idName());
        model.addAttribute("sportMap", logic.getSport_idName());



        return"HomePage/account"; 
    }


    // This is the endpoint for updating the user's details.
    @Transactional
    @PostMapping("/user/updateUser")
    public String updateUser(@RequestParam Map<String, String> updateuser, HttpServletResponse response, Model model, HttpSession session, RedirectAttributes redirectAttributes){
        System.out.println("Updating user");

        // Get the user from the session.
        String userEmail = (String) session.getAttribute("loggedInUser");

        // If the user is not logged in, return an error page or a 404 response
        if (userEmail == null) {
            return "/ErrorPage/404.html"; 
        }

        // Get the new info from the page.
        String name = updateuser.get("name");
        String email = updateuser.get("email");
        String password = updateuser.get("password");

        // Update the user in the database.
        userRepo.updateUserDetailsByEmail(userEmail, name, email, password);

        session.setAttribute("loggedInUser", email);

        // Add success message as a flash attribute
        redirectAttributes.addFlashAttribute("errorMessage1", "User details updated successfully.");

        return "redirect:/user/account";
    }


    // This is the endpoint for deleting the user.
    @Transactional
    @PostMapping("/user/deleteUser")
    public String deleteUser(@RequestParam Map<String, String> deleteuser, HttpServletResponse response, Model model, HttpSession session, RedirectAttributes redirectAttributes){
        System.out.println("Deleting user");

        // Get the user from the session.
        String userEmail = (String) session.getAttribute("loggedInUser");
        String thepassword = userRepo.findByEmail(userEmail).get(0).getPassword();

        // If the user is not logged in, return an error page or a 404 response
        if (userEmail == null) {
            return "/ErrorPage/404.html"; 
        }
        

        // Get the password from the page.
        String password = deleteuser.get("password");

        // Check if the password is correct.
        if (!password.equals(thepassword)) {
            response.setStatus(401);
            System.out.println("Incorrect password");

            // Add success message as a flash attribute
            redirectAttributes.addFlashAttribute("errorMessage2", "Incorrect password, please try again.");

            return "redirect:/user/account";
        }

        // Delete the user from the database.
        userRepo.deleteUserByPassword(password, userEmail);

        // Remove the user from the session.
        session.removeAttribute("loggedInUser");

        return "redirect:/home";
    }


    // This is the endpoint for logging out.
    @PostMapping("/user/logoutUser")
    public String deleteUser(HttpServletResponse response, Model model, HttpSession session){
        System.out.println("Logging out user");

        // Remove the user from the session.
        session.removeAttribute("loggedInUser");

        session.invalidate();

        return "redirect:/home";
    }

    @GetMapping("/tickets")
    public String getTicketsForUser(HttpServletResponse response, Model model, HttpSession session){ {

        User user = userRepo.findByEmail((String) session.getAttribute("loggedInUser")).get(0);
        List<Booking> bookings = bookingRepo.findByUserId(user.getUid());

        model.addAttribute("bookings", bookings);

        return "HomePage/tickets";
    }
}

@GetMapping("/presentation")
public String getMethodName() {
    return "/Presentation/Presentation.html";
}


@PostMapping("/contact")
    public String contactUs(
        @RequestParam("name") String name,
        @RequestParam("email") String email,
        @RequestParam("phone") String phone,
        @RequestParam("message") String message, RedirectAttributes redirectAttributes) {
            System.out.println("Contact us");

        mailSender.sendContactUsEmail(name, email, phone, message);
        return "redirect:/home";
    }

    @GetMapping("/")
    public String getHome() {
        System.out.println("ok");
        return "redirect:/home";
    }

    
    


    





}


