package com.cmpt276.cinepass.models;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


// this is the repository for the Concert class
public interface ConcertRepository extends JpaRepository<Concert, Integer> {
    
    List<Concert> findByName(String name);
    List<Concert> findByDate(String date);
    List<Concert> findByTime(String time);
    List<Concert> findByLocation(String location);

    @Query("SELECT c FROM Concert c ORDER BY c.date DESC")
    List<Concert> findLatestConcerts();

    @Query("SELECT c FROM Concert c ORDER BY c.rating DESC")
    List<Concert> findTopRatedConcerts();

    // can implement some more ways to get concerts



}
