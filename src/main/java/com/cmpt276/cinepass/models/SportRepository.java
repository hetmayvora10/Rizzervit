package com.cmpt276.cinepass.models;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface SportRepository extends JpaRepository<Sport, Integer> {
    List<Sport> findByName(String name);
    List<Sport> findByDate(String date);
    List<Sport> findByTime(String time);
    List<Sport> findByLocation(String location);
    List<Sport> findByUid(int uid);
    List<Sport> findByDescription(String description);

    @Query("SELECT s FROM Sport s ORDER BY s.date DESC")
    List<Sport> findLatestSports();

    @Query("SELECT s FROM Sport s ORDER BY s.time DESC")
    List<Sport> findLatestTimes();

    @Query("SELECT s FROM Sport s WHERE s.location = 'Vancouver' ")
    List<Sport> findVancouverSports(); // used to find sports in Vancouver

    @Query("SELECT s FROM Sport s WHERE s.location = 'Surrey' ")
    List<Sport> findSurreySports();
    
}