package com.cmpt276.cinepass.models;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


// This interface is the repository for the User class.
@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    List<User> findByName(String name);
    List<User> findByEmail(String email);
    List<User> findByPassword(String password);

    @Modifying
    @Query("UPDATE User u SET u.password = ?4, u.name = ?2, u.email = ?3 WHERE u.email = ?1")
    int updateUserDetailsByEmail(String currentEmail, String newName, String newEmail, String newPassword);

    @Modifying
    @Query("DELETE FROM User u WHERE u.password = ?1 AND u.email = ?2")
    int deleteUserByPassword(String password, String email);



    // Future work: Implement a method to find users in different ways.

}
