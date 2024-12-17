package com.cmpt276.cinepass.models;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface theaterRepositry extends JpaRepository<theater,Integer> 
{

    List<theater> findById(int uid);
    List<theater> findByName(String name);
    List<theater> findByCity(String city);


    @Query("Select t FROM theater t WHERE t.uid!=0")
    List<theater> findTheaters();

    @Query("Select t From theater t where t.city=?1")
    List<theater> findTheatersByCity(String city);
    
}

