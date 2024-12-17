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
public class SportControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private SportRepository sportRepo;

    private Sport sport;

    @BeforeEach
    public void setUp() {
        sport = new Sport();
        sport.setName("football");
    }

    @Test
    public void testShowAllConcerts() throws Exception {
        given(sportRepo.findAll()).willReturn(Collections.emptyList());

        mockMvc.perform(get("/sports/showAll"))
                .andExpect(status().isOk())
                .andExpect(view().name("sports/showAll"));
    }
    @Test
    public void testGetsportDetails() throws Exception {
        given(sportRepo.findByName("football")).willReturn(Collections.singletonList(sport));

        int id = sport.getUid();

        mockMvc.perform(post("/sports/" + id)
                .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                .andExpect(status().isOk());
    }


    @Test
    public void testBookSportNotLoggedIn() throws Exception {
        given(sportRepo.findByUid(1)).willReturn(Collections.singletonList(sport));

        mockMvc.perform(post("/sports/1")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .param("seats", "A1,A2")
                .param("quantity", "2"))
                .andExpect(status().isOk())
                .andExpect(view().name("/HomePage/needToLogin.html"));
    }
}

    