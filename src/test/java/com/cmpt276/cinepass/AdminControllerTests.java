package com.cmpt276.cinepass;

import static org.mockito.Mockito.*;

import com.cmpt276.cinepass.controllers.AdminController;
import com.cmpt276.cinepass.controllers.Logic;
import com.cmpt276.cinepass.models.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.ui.Model;
import jakarta.servlet.http.HttpSession;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class AdminControllerTests {

    private MockMvc mockMvc;

    @Mock
    private UserRepository userRepository;

    @Mock
    private MovieRepository movieRepository;

    @Mock
    private ConcertRepository concertRepository;

    @Mock
    private Logic logic;

    @InjectMocks
    private AdminController adminController;

    @Mock
    private HttpSession session;

    @Mock
    private Model model;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(adminController).build();
    }

    @Test
    public void testGetMethodName_AdminAccess() throws Exception {
        when(logic.isAdmin(session)).thenReturn(true);
        List<Movie> movies = Arrays.asList(new Movie(), new Movie());
        when(movieRepository.findLatestMovies()).thenReturn(movies);

        String viewName = adminController.getMethodName(model, session);

        verify(model).addAttribute("movies", movies);
        assertEquals("Admin/AdminMovies", viewName);
    }

    @Test
    public void testGetMethodName_NonAdminAccess() throws Exception {
        when(logic.isAdmin(session)).thenReturn(false);

        String viewName = adminController.getMethodName(model, session);

        assertEquals("ErrorPage/401", viewName);
    }

    @Test
    public void testGetMethodName_AdminAccess_NoMovies() throws Exception {
        when(logic.isAdmin(session)).thenReturn(true);
        when(movieRepository.findLatestMovies()).thenReturn(Arrays.asList());

        String viewName = adminController.getMethodName(model, session);

        verify(model).addAttribute("movies", Arrays.asList());
        assertEquals("Admin/AdminMovies", viewName);
}

    @Test
    public void testGetMethodName_AdminAccess_NullMovies() throws Exception {
        when(logic.isAdmin(session)).thenReturn(true);
        when(movieRepository.findLatestMovies()).thenReturn(null);

        String viewName = adminController.getMethodName(model, session);

        verify(model).addAttribute("movies", null);
        assertEquals("Admin/AdminMovies", viewName);
}

    @Test
    public void testGetMethodName_AdminAccess_SingleMovie() throws Exception {
        when(logic.isAdmin(session)).thenReturn(true);
        List<Movie> movies = Arrays.asList(new Movie());
        when(movieRepository.findLatestMovies()).thenReturn(movies);

        String viewName = adminController.getMethodName(model, session);

        verify(model).addAttribute("movies", movies);
        assertEquals("Admin/AdminMovies", viewName);
}

    @Test
        public void testGetMethodName_AdminAccess_MultipleMovies() throws Exception {
        when(logic.isAdmin(session)).thenReturn(true);
        List<Movie> movies = Arrays.asList(new Movie(), new Movie(), new Movie());
        when(movieRepository.findLatestMovies()).thenReturn(movies);

        String viewName = adminController.getMethodName(model, session);

        verify(model).addAttribute("movies", movies);
        assertEquals("Admin/AdminMovies", viewName);
    }
}
