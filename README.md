# RizzervIT Web Application

RizzervIT is a web application designed to manage movie listings, user registrations, and bookings for movies, concerts, and sports events. Users can browse available movies, concerts, and sports events, book tickets, and view their past orders. The application includes user authentication, allowing users to register, log in, and manage their accounts. Admin functionalities include adding new movies, concerts, and sports events. The application is built using Spring Boot, Thymeleaf, and integrates with a database for data persistence. Below is a detailed explanation of the functionality and code structure.

**Admin Username and Password**
- The username and password for the admin access is name = 'admin', email = 'admin@gmail.com', password = 'admin'.
- The admin access allows the admin to view current users, add a new concert, movie, or sport.

### Table of Contents
- [RizzervIT Web Application](#rizzervit-web-application)
    - [Table of Contents](#table-of-contents)
    - [Project Overview](#project-overview)
    - [Project Directory Layout](#project-directory-layout)
    - [Technologies Used](#technologies-used)
    - [Installation and Setup](#installation-and-setup)
    - [Controllers](#controllers)
      - [MovieController.java](#moviecontrollerjava)
      - [UserController.java](#usercontrollerjava)
      - [ConcertController.java](#concertcontrollerjava)
      - [SportController.java](#sportcontrollerjava)
      - [Key Components](#key-components)
    - [Endpoints](#endpoints)
      - [Movie-Related Endpoints](#movie-related-endpoints)
      - [Concert-Related Endpoints](#concert-related-endpoints)
      - [Sport-Related Endpoints](#sport-related-endpoints)
      - [User-Related Endpoints](#user-related-endpoints)
      - [Authentication Endpoints](#authentication-endpoints)
      - [Homepage Endpoint](#homepage-endpoint)
    - [DataBase encryption](#database-encryption)
    - [Future Work](#future-work)
    - [Test Cases](#test-cases)
    - [GitHub Issues](#github-issues)
    - [Retrospective Document](#retrospective-document)

### Project Overview

The **RizzervIT** web application is a comprehensive movie database and user management system. It includes functionality to:
- Display all available movies, concerts, and sports events.
- Perform user login and display the latest movies upon successful login.
- Book movies, concerts, and sports events with all the necessary information.
- Manage user accounts, including registration, login, and profile updates.
- Admin functionalities to add new movies, concerts, and sports events.

### Project Directory Layout

    RizzervIT/
    ├── src/
    │   ├── main/
    │   │   ├── java/
    │   │   │   └── com/
    │   │   │       └── cmpt276/
    │   │   │           └── cinepass/
    │   │   │               ├── controllers/
    │   │   │               │   ├── MovieController.java
    │   │   │               │   ├── UserController.java
    │   │   │               │   ├── ConcertController.java
    │   │   │               │   ├── SportController.java
    │   │   │               │   ├── AuthController.java
    │   │   │               ├── models/
    │   │   │               │   ├── Movie.java
    │   │   │               │   ├── User.java
    │   │   │               │   ├── Concert.java
    │   │   │               │   ├── Sport.java
    │   │   │               │   └── Booking.java
    │   │   │               ├── repositories/
    │   │   │               │   ├── MovieRepository.java
    │   │   │               │   ├── UserRepository.java
    │   │   │               │   ├── ConcertRepository.java
    │   │   │               │   ├── SportRepository.java
    │   │   │               │   └── BookingRepository.java
    │   │   │               ├── services/
    │   │   │               │   ├── UserService.java
    │   │   │               │   ├── EmailService.java
    │   │   │               └── CinePassApplication.java
    │   │   ├── resources/
    │   │   │   ├── static/
    │   │   │   │   ├── css/
    │   │   │   │   │   ├── 404.css
    │   │   │   │   │   ├── aboutStyle.css
    │   │   │   │   │   ├── accountStyle.css
    │   │   │   │   │   ├── homeStyle.css
    │   │   │   │   │   ├── movies.css
    │   │   │   │   │   ├── sign-upStyle.css
    │   │   │   │   │   ├── showAllConcerts.css
    │   │   │   │   │   ├── selectSeat.css
    │   │   │   │   │   ├── trial.css
    │   │   │   │   │   └── ticketpopup.css
    │   │   │   │   ├── img/
    │   │   │   │   │   ├── website-logo.png
    │   │   │   │   │   ├── add1.png
    │   │   │   │   │   ├── add2.png
    │   │   │   │   │   ├── add3.png
    │   │   │   │   │   ├── add4.png
    │   │   │   │   │   ├── background2.jpeg
    │   │   │   │   │   ├── CAR.png
    │   │   │   │   │   ├── facebook.png
    │   │   │   │   │   ├── instagram.png
    │   │   │   │   │   ├── location.png
    │   │   │   │   │   ├── r-logo.png
    │   │   │   │   ├── js/
    │   │   │   │   │   ├── ticketpopup.js
    │   │   │   │   │   ├── homescript.js
    │   │   │   │   │   ├── selectSeats.js
    │   │   │   ├── templates/
    │   │   │   │   ├── HomePage/
    │   │   │   │   │   ├── home.html
    │   │   │   │   │   ├── login.html
    │   │   │   │   │   ├── register.html
    │   │   │   │   │   ├── needToLogin.html
    │   │   │   │   ├── movies/
    │   │   │   │   │   ├── MovieDetails.html
    │   │   │   │   │   ├── showAll.html
    │   │   │   │   │   ├── confirmation.html
    │   │   │   │   │   ├── added.html
    │   │   │   │   ├── concerts/
    │   │   │   │   │   ├── ConcertDetails.html
    │   │   │   │   │   ├── showAll.html
    │   │   │   │   ├── sports/
    │   │   │   │   │   ├── SportDetails.html
    │   │   │   │   │   ├── showAll.html
    │   │   │   │   │   ├── addedSport.html
    │   │   │   │   ├── ErrorPage/
    │   │   │   │   │   ├── 404.html
    │   │   │   │   │   ├── 400.html
    │   │   │   │   │   ├── 403.html
    │   │   │   ├── application.properties
    │   ├── test/
    │   │   ├── java/
    │   │   │   └── com/
    │   │   │       └── cmpt276/
    │   │   │           └── cinepass/
    │   │   │               ├── controllers/
    │   │   │               │   ├── MovieControllerTests.java
    │   │   │               │   ├── UserControllerTests.java
    │   │   │               │   ├── ConcertControllerTests.java
    │   │   │               │   ├── SportControllerTests.java
    │   │   │               └── CinePassApplicationTests.java
    ├── .gitignore
    ├── README.md
    ├── pom.xml

### Technologies Used

- **Spring Boot**: Used for creating the RESTful API and handling server-side logic.
- **Java**: The programming language used to build the core functionality of the application.
- **JPA (Java Persistence API)**: Used for database operations (CRUD) on `Movie` and `User` entities.
- **Thymeleaf**: Template engine used for rendering views on the frontend.
- **Jakarta Servlet API**: Used for handling HTTP sessions and requests.

### Installation and Setup

1. **Clone the Repository**

    ```bash
    git clone https://github.sfu.ca/kss31/CMPT-276.git
    ```

2. **Run the Application**

    Use Maven or your preferred build tool to run the application:

    ```bash
    mvn spring-boot:run
    ```

3. **Access the Application**

    Open your browser and navigate to: 
    ```bash
    http://localhost:8080/home
    ```

4. **Access it through the web**
    ```bash
    https://rizzervit.onrender.com/home
    ```

### Controllers

#### MovieController.java

The `MovieController` class handles requests related to movies, users, and login functionality. It uses `@Autowired` to inject the `MovieRepository`, `ConcertRepository`, `SportRepository`, `EmailController`, `BookingRepository`, and `UserRepository` for performing database operations.

#### UserController.java

The `UserController` class handles user-related requests such as registration, login, and account management. It uses `@Autowired` to inject the `UserRepository` and `UserService` for performing database operations and business logic.

#### ConcertController.java

The `ConcertController` class handles requests related to concerts. It uses `@Autowired` to inject the `ConcertRepository` for performing database operations.

#### SportController.java

The `SportController` class handles requests related to sports events. It uses `@Autowired` to inject the `SportRepository` for performing database operations.

#### Key Components:
- **Repositories**: 
  - `MovieRepository`: Handles interactions with the `Movie` entity in the database.
  - `ConcertRepository`: Handles interactions with the `Concert` entity in the database.
  - `SportRepository`: Handles interactions with the `Sport` entity in the database.
  - `BookingRepository`: Handles interactions with the `Booking` entity in the database.
  - `UserRepository`: Handles interactions with the `User` entity in the database.

- **Services**:
  - `UserService`: Handles business logic related to user registration, login, and account management.
  - `EmailService`: Handles email sending logic and processes. Emails are sent to customers when they sign up for the first time and when they make a booking. Emails are also sent to the admin when a user submits the contact us form.

- **Endpoints**: These handle requests and responses using `@GetMapping` and `@PostMapping` annotations.

### Endpoints

#### Movie-Related Endpoints

1. **View All Movies**
- **URL**: `/movies/showAll`
- **Method**: `GET`
- **Description**: Fetches and displays all movies stored in the database.
- **Model Attribute**: `mo` (movie list)

2. **Add a Movie**
- **URL**: `/movies/add`
- **Method**: `POST`
- **Description**: Accepts form data to create and add a new movie to the database.
- **Parameters**: Expects movie details such as `name`, `date`, `rating`, `genre`, etc.

3. **Showing details of a particular Movie**
- **URL**: `/movies/{name}`
- **Method**: `GET`
- **Description**: It is used to get the details of a movie. If the movies that is searched for does not exist, then the user is redirected to the `error/404` page.

4. **Booking a movie**
- **URL**: `/movies/{name}`
- **Method**: `POST`
- **Description**: It is used to book a particular movie. If the user is signed in, then the movie is booked along with the unique movieID of the movie and the userID of the user. It is saved in Booking table in the database. If the user is not logged in, then it redirects the user to the Login page.
The user is also sent an email with the confirmation of their ticket.

5. **Searching for a movie**
- **URL**: `/search/movie`
- **Method**: `POST`
- **Description**: It is used to search for a particular movie, it expects the name of a movie as a `RequestParam` and then searches for that movie in the database. If the movie is found, it returns the `/movie/movieDetails` page with a movieList that contains the movie.
- **Parameters**: It expects a `RequestParam (Query)` this is the name of the movie that the user is searching for using the search bar.

#### Concert-Related Endpoints

1. **View All Concerts**
- **URL**: `/concerts/showAll`
- **Method**: `GET`
- **Description**: Fetches and displays all concerts stored in the database.
- **Model Attribute**: `co` (concert list)

2. **Add a Concert**
- **URL**: `/concerts/add`
- **Method**: `POST`
- **Description**: Accepts form data to create and add a new concert to the database.
- **Parameters**: Expects movie details such as `name`, `date`, `rating`, `location`, etc.

3. ** Showing details of a particular Concert**
- **URL**: `/concert/{name}`
- **Method**: `GET`
- **Description**: It is used to get the details of a concert. If the concert that is searched for does not exist, then the user is redirected to the `error/404` page.

4. **Booking a Concert**
- **URL**: `/movies/{name}`
- **Method**: `POST`
- **Description**: It is used to book a particular concert. If the user is signed in, then the concert is booked along with the unique concertID of the concert and the userID of the user. It is saved in Booking table in the database. If the user is not logged in, then it redirects the user to the Login page. The user is also sent an email with the confirmation of their ticket.

5. **Searching for a concert**
- **URL**: `/search/concert`
- **Method**: `POST`
- **Description**: It is used to search for a particular concert, it expects the name of a concert as a `RequestParam` and then searches for that concert in the database. If the concert is found, it returns the `/concert/concertDetails` page with a concertList that contains the concert.
- **Parameters**: It expects a `RequestParam (Query)` this is the name of the concert that the user is searching for using the search bar.



#### Sport-Related Endpoints

1. **View All Sports**
- **URL**: `/Sports/showAll`
- **Method**: `GET`
- **Description**: Fetches and displays all Sports stored in the database.
- **Model Attribute**: `co` (Sport list)

2. **Add a Sport**
- **URL**: `/Sports/add`
- **Method**: `POST`
- **Description**: Accepts form data to create and add a new Sport to the database.
- **Parameters**: Expects movie details such as `name`, `date`, `rating`, `location`, etc.

3. **Showing details of a particular Sport**
- **URL**: `/Sport/{name}`
- **Method**: `GET`
- **Description**: It is used to get the details of a Sport. If the Sport that is searched for does not exist, then the user is redirected to the `error/404` page.

4. **Booking a Sport**
- **URL**: `/movies/{name}`
- **Method**: `POST`
- **Description**: It is used to book a particular Sport. If the user is signed in, then the Sport is booked along with the unique SportID of the Sport and the userID of the user. It is saved in Booking table in the database. If the user is not logged in, then it redirects the user to the Login page. The user is also sent an email with the confirmation of their ticket.

5. **Searching for a sport**
- **URL**: `/search/sport`
- **Method**: `POST`
- **Description**: It is used to search for a particular sport, it expects the name of a sport as a `RequestParam` and then searches for that sport in the database. If the sport is found, it returns the `/sport/sportDetails` page with a sportList that contains the sport.
- **Parameters**: It expects a `RequestParam (Query)` this is the name of the sport that the user is searching for using the search bar.

#### User-Related Endpoints

1. **View All Users**
- **URL**: `/users/showAll`
- **Method**: `GET`
- **Description**: Fetches and displays all users registered in the database.
- **Model Attribute**: `us` (user list)

2. **Add a User**
- **URL**: `/users/add`
- **Method**: `POST`
- **Description**: Accepts form data to create and add a new user to the database.
- **Parameters**: Expects user details such as `name`, `email`, `password`.

3. **Viewing the account page of a user**
- **URL**: `user/account`
- **Method**: `GET`
- **Description**: This endpoint is used to view the account page of the user. If no user is signed in, then the user is redirected to `error/404`. If the user is logged in, then the account details are shown.

4. **Updating the details of a user**
- **URL**: `/user/updateUser`
- **Method**: `POST`
- **Description**: This endpoint is used to update the details of a user. If no user is logged in, then the user is redirected to `error/404`. If the user is logged in, the the user is shown the details where it can be updated.

5. **Deleting an account**
- **URL**: `/user/deleteUser`
- **Method**: `POST`
- **Description**: This endpoint is used to delete an account of a user. If no user is logged in, then the user is redirected to `error/404`. If the user is logged in, then the users account is deleted from the database.

6. **Logout**
- **URL**: `/user/logoutUser`
- **Method**: `POST`
- **Description**: This endpoint is used to log out the user by invalidating the session.

#### Authentication Endpoints

1. **Login**
- **URL**: `/login`
- **Method**: `POST`
- **Description**: Authenticates a user by checking their email and password. Upon successful login, the user is redirected to the homepage displaying the latest movies.
- **Parameters**: Expects user `email` and `password`.
- **Session**: On successful login, the user's email is stored in the session under the key `loggedInUser`.

#### Homepage Endpoint

1. **Home**
- **URL**: `/home`
- **Method**: `GET`
- **Description**: Displays the homepage, showing the latest 5 movies.
- **Model Attribute**: `mo` (list of latest movies)

### DataBase Encryption

#### Using BCrypt for Password Encryption

To ensure the security of user passwords, the RizzervIT application uses BCrypt for password encryption. BCrypt is a strong hashing algorithm that incorporates a salt to protect against rainbow table attacks and is computationally intensive to protect against brute-force attacks.

#### How BCrypt Works

1. **Salting**: BCrypt generates a unique salt for each password. A salt is a random value added to the password before hashing to ensure that even identical passwords have different hashes.
2. **Hashing**: BCrypt applies the hashing algorithm multiple times (configurable work factor) to make the hashing process slow and computationally expensive, which helps protect against brute-force attacks.
3. **Storing**: The resulting hash, along with the salt, is stored in the database. When a user logs in, the application hashes the provided password with the same salt and compares it to the stored hash.

#### Implementation in RizzervIT

The password encryption is handled in the `UserService` class. Below is an example of how BCrypt is used to encrypt passwords before storing them in the database:

```java
package com.cmpt276.cinepass.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.cmpt276.cinepass.models.User;
import com.cmpt276.cinepass.repositories.UserRepository;

@Service
public class UserService {

    @Autowired 
    private UserRepository userRepo;

    // here 12 is the strength of the encryption
    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public void registerUserToDB(User user){
        System.out.println("in registerUserToDB");
        user.setPassword(encoder.encode(user.getPassword()));
        userRepo.save(user);

        // first it will set the password to the encrypted password
        // then it will save the user to the database
    }
}
```

**Benefits of Using BCrypt**

**`Security`**: BCrypt is designed to be slow and computationally expensive, making it difficult for attackers to crack passwords using brute-force attacks.

**`Salting`**: Each password is hashed with a unique salt, ensuring that even identical passwords have different hashes.

**`Adaptability`**: The work factor (number of hashing rounds) can be increased over time to keep up with advancements in hardware capabilities.
By using BCrypt for password encryption, the RizzervIT application ensures that user passwords are stored securely in the database, protecting against common attack vectors.


### Future Work

- **Order Tickets**: Implement a system where users can order movie tickets.
- **View Orders**: Allow users to view their past orders.

### Test Cases 


1. The testGetLatestMovies method tests the `/movies/showAll` endpoint. It performs a GET request and expects a 200 OK status and a view named `/movies/showAll`. ![s1](screenshots/test1.png)


2. The testSearchMovies method tests the `/search/movie endpoint`. It sets up the mock repository to return a list containing the movie object when findByName is called with any string. It then performs a POST request with a query parameter "Test Movie" and expects a 200 OK status and a view named `movies/MovieDetails.html`. ![s1](screenshots/test2.png)

3. The testInvalidSearch method tests the same endpoint but simulates a scenario where no movies are found. The mock repository returns an empty list, and the test expects a 200 OK status and a view named `/ErrorPage/404.html`.![s1](screenshots/test3.png)

4. The testAdminAuth method tests the `/adminAuth` endpoint for successful admin authentication. It performs a POST request with valid admin credentials and expects a 200 OK status and a view named `users/showAll`. ![s1](screenshots/test4.png)

5. The testInvalidAdminAuth method tests the same endpoint with invalid credentials. It expects a 401 Unauthorized status and a view named `/ErrorPage/404.html`. ![s1](screenshots/test5.png)

6. The testShowAllConcerts method tests whether we are redirected to the `/concerts/showAll` page where all the concerts are shown and the user can further book a concert. ![s1](screenshots/test6.png)

7. The testGetConcertDetails method tests whether we get response code `200` after performing `/concerts/Drake`. Drake is the name of a concert of a concert in the database. ![s1](screenshots/test7.png)

8. The testBookConcert method tests whether we can book a concert. It performs a `POST` request on `/concert/Drake` and sends the necessary Parameters and checks if the response code is `2xx` which is a successful request. It expects `/HomePage/needToLogin.html` as the user is not logged in and a user has to be logged in to book a concert. ![s1](screenshots/test8.png)

9. The testShowAllSports method tests whether we are redirected to the `/sports/showAll` page where all the sports are shown and the user can further book a sport. ![s1](screenshots/test9.png)

10. The testGetSportDetails method tests whether the response code is `200` after performing `/concerts/id`. Where `ID` is the unique id of the sport. Initially we also send `football` as the sport to get the sport and from there we get the unique ID ![s1](screenshots/test10.png)

11. The testBookSport method tests whether we can book a sport. It performs a `POST` request on `/sports/1` where 1 represents the unique sportID it also sends the necessary Parameters and checks if the response code is `2xx` which is a successful request. It expects `/HomePage/needToLogin.html` as the user is not logged in and a user has to be logged in to book a sport. ![s1](screenshots/test11.png)


### GitHub Issues

- Below are all the GitHub Issues ![s1](screenshots/github-issues.png)

### Retrospective Document

**Retrospective Document for Iteration 2**

1.  **`Goals and Objectives for Iteration 2`**
Our goal was to create a movie website, RizzervIT, for which we submitted a prototype for Iteration 1 with almost all functionalities. We have expanded the prototype of the site to book concerts, sports tickets and we will further expand it to book plays and other events tickets. We have added many functionalities which are further described in the README. The objective for Iteration 2 was to ensure easy navigation for the user through the site, effortless backend and frontend integration and efficient seamless working of the site.

2.  **`What went Well`**
• Adding Google Maps for location selection provided more immersive and practical experience for users, allowing them to easily select the location.

• We enhanced the user experience by the inclusion of new themed pages for ticket numbers, seat selection, and payment. This added layer on interactivity, making the booking process smoother and more intuitive for users.

• The efficient Spring Boot backend now supports mailing and logout functionalities, which improved user satisfaction by enabling automatic confirmations and secure logouts.

• Making a Booking class that helped us store the concerts, sports and movies booked by a customer in the database. 

• We were able to use Git efficiently than iteration 1. There were quite less merge and code conflicts, and the team was working effortlessly throughout. 

• The collaboration between front-end and back-end teams improved through clear goals and better communication, leading to quick problem resolution and enhanced features. 

3.  **`What went Wrong`**
• Complexity in UI Enhancements: Balancing a simple layout while adding the new features and functionalities required multiple design iteration, consuming time to finalize the best visual appeal and usability. 

• API Data Synchronization Issues: Although API Integration improved from the first iteration, maintaining consistency between data in multiple new pages and features introduced some synchronization challenge. 

• Integrating the APIs with the frontend took longer than anticipated. Discrepancies in the data formats between the backend and frontend led to multiple rounds of adjustments. This not only delayed the key features implementation like concerts, sports and play but also consumed additional testing time to ensure seamless data flow. 

4.  **`Things to Improve`** 
• Despite enhancements, further refinements are needed to align the new features with a unified and visually appealing UI. More focus should be placed on improving elements like color consistency, interactive elements, and intuitive navigation.

• Continued improvements in API design and handling are necessary to streamline data synchronization, especially with the integration of new features like Google Maps and additional pages.

• As more features are added, it’s critical to perform comprehensive testing to ensure optimal website performance and responsiveness.

• Going forward, we aim to expand event booking for concerts, plays, and shows, requiring additional page development and back-end modifications to handle these event types smoothly.

• Few pages for the movie booking still lack backend integration which needs to be looked onto further before the presentation.

• Enhancing the booking system for the user so that user can easily view or cancel the bookings made by them.

# Event Booking Application

## Future Work

### Expand Event Types  
- Add support for booking additional event types, such as plays and shows.

### Mobile Responsiveness  
- Improve the application's mobile responsiveness for a better user experience on mobile devices.

### Advanced Search  
- Implement advanced search functionality to allow users to filter events based on various criteria.

### User Notifications  
- Add user notifications for booking confirmations, reminders, and updates.

### Payment Integration  
- Integrate a payment gateway to handle online payments for bookings.

### User Reviews and Ratings  
- Enable users to leave reviews and ratings for events they have attended.

---

## Test Cases

### User Registration  
- Validate input fields.  
- Test successful account creation. 
- Creates an account and successfully adds the user to the database

### User Login  
- Validate user credentials.  
- Test successful authentication.  
- Authenticates the users nemail and password through BCrypt.

### Movie Listing  
- Ensure proper display of movie listings.  
- Test pagination and filtering options.  
- Allows the user to search any movie of their choice.

### Concert Listing  
- Verify concert listings display correctly.  
- Test pagination and filtering options. 
- Allows the user to search any concert of their choice. 


### Sport Listing
-Test the display of sport listings, including pagination and filtering options.
- Allows the user to search any sport of their choice.


### Booking Process
 Test the booking process for movies, concerts, and sports events, including seat selection and quantity validation.


### Account Management
Test the account management features, including updating user details and deleting the account.


### Admin Functions
Test the admin functions, including adding new movies, concerts, and sports event




