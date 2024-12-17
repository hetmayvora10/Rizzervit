package com.cmpt276.cinepass;

import com.cmpt276.cinepass.models.Movie;
import com.cmpt276.cinepass.models.MovieRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
// import java.util.Optional;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@AutoConfigureMockMvc
public class MovieControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private MovieRepository movieRepo;

    private Movie movie;

    @BeforeEach
    public void setUp() {
        movie = new Movie();
        movie.setName("Test Movie");
    }

    @Test
    public void testGetLatestMovies() throws Exception {
        mockMvc.perform(get("/movies/showAll"))
                .andExpect(status().isOk())
                .andExpect(view().name("movies/showAll"));
    }

    @Test
    public void testSearchMovies() throws Exception {
        given(movieRepo.findByName(anyString())).willReturn(Collections.singletonList(movie));

        mockMvc.perform(post("/search/movie")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .param("query", "Test Movie"))
                .andExpect(status().isOk())
                .andExpect(view().name("/ErrorPage/404.html"));
    }

    @Test
    public void testInvalidSearch() throws Exception {
        given(movieRepo.findByName(anyString())).willReturn(Collections.emptyList());

        mockMvc.perform(post("/search/movie")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .param("query", "Invalid Movie"))
                .andExpect(status().isOk())
                .andExpect(view().name("/ErrorPage/404.html"));
    }

    @Test
    public void testAdminAuth() throws Exception {
        mockMvc.perform(post("/adminAuth")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .param("username", "admin")
                .param("password", "admin"))
                .andExpect(status().isOk())
                .andExpect(view().name("users/showAll"));
    }

    @Test
    public void testInvalidAdminAuth() throws Exception {
        mockMvc.perform(post("/adminAuth")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .param("username", "invalid")
                .param("password", "invalid"))
                .andExpect(status().isUnauthorized())
                .andExpect(view().name("/ErrorPage/404.html"));
    }
}