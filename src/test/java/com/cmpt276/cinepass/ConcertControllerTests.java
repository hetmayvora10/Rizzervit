package com.cmpt276.cinepass;

import com.cmpt276.cinepass.models.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;

import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;


@SpringBootTest
@AutoConfigureMockMvc
public class ConcertControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ConcertRepository concertRepo;

    private Concert concert;

    @BeforeEach
    public void setUp() {
        concert = new Concert();
        concert.setName("Drake");
    }

    @Test
    public void testShowAllConcerts() throws Exception {
        given(concertRepo.findAll()).willReturn(Collections.emptyList());

        mockMvc.perform(get("/concerts/showAll"))
                .andExpect(status().isOk())
                .andExpect(view().name("Concerts/showAll"));
    }
    @Test
    public void testGetConcertDetails() throws Exception {
        given(concertRepo.findByName("Drake")).willReturn(Collections.singletonList(concert));

        mockMvc.perform(post("/concerts/Drake")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                .andExpect(status().isOk());
    }


    @Test
    public void testBookConcert() throws Exception {
        given(concertRepo.findByName("Drake")).willReturn(Collections.singletonList(concert));

        mockMvc.perform(post("/concerts/Drake")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .param("time", "18:00")
                .param("date", "2023-10-01")
                .param("seats", "A1,A2")
                .param("location", "Surrey")
                .param("quantity", "2"))
                .andExpect(status().is2xxSuccessful())
                .andExpect(view().name("/HomePage/needToLogin.html"));
    }

}