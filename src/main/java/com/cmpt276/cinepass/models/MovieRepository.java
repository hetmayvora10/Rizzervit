package com.cmpt276.cinepass.models;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


// This interface is the repository for the Movie class.
public interface MovieRepository extends JpaRepository<Movie, Integer> {
    List<Movie> findByName(String name);
    List<Movie> findByGenre(String genre);
    List<Movie> findByDirector(String director);
    List<Movie> findByRating(Double rating);
    List<Movie> findByDate(String releaseDate);

    @Query("SELECT m FROM Movie m ORDER BY m.date DESC")
    List<Movie> findLatestMovies();

    @Query("SELECT m FROM Movie m ORDER BY m.rating DESC")
    List<Movie> findTopRatedMovies();

    @Query("SELECT m FROM Movie m WHERE m.genre = 'action' ")
    List<Movie> findActionMovies(); // used to find action movies

    // Future work: Implement a method to find movies in different ways.

}
