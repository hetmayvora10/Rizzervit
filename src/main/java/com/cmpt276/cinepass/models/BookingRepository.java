package com.cmpt276.cinepass.models;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


// This interface is the repository for the Bookings class.
public interface BookingRepository extends JpaRepository<Booking, Integer>{
    List<Booking> findByUserId(int userId);
    List<Booking> findByMovieId(int movieId);
    List<Booking> findByPlace(String place);

    @Query("SELECT b FROM Booking b WHERE b.userId = ?1 AND b.movieId != 0")
    List<Booking> findMovieBookings(int userId);

    // @Query("SELECT m.name, b.place, b.bookDate, b.time, b.quantity, b.seats FROM Booking b JOIN Movies m on m.id=b.movieid WHERE b.userId = ?1 AND b.movieId != 0")
    // List<Booking> findMovieBookings(int userId);

    @Query("SELECT b FROM Booking b WHERE b.userId = ?1 AND b.sportsId IS NOT NULL")
    List<Booking> findSportsBookings(int userId);

    @Query("SELECT b FROM Booking b WHERE b.userId = ?1 AND b.concertId IS NOT NULL")
    List<Booking> findConcertBookings(int userId);

    // Future work: Implement a method to find orders in different ways.

}
