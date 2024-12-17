package com.cmpt276.cinepass;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import com.cmpt276.cinepass.Service.UserService;
import com.cmpt276.cinepass.controllers.EmailController;
import com.cmpt276.cinepass.controllers.Logic;
import com.cmpt276.cinepass.controllers.UserController;
import com.cmpt276.cinepass.models.BookingRepository;
import com.cmpt276.cinepass.models.User;
import com.cmpt276.cinepass.models.UserRepository;




public class UserControllerTest {

    private MockMvc mockMvc;

    @Mock
    private Logic logic;

    @Mock
    private EmailController mailSender;

    @Mock
    private UserRepository userRepo;

    @Mock
    private BookingRepository bookingRepo;

    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(userController).build();
    }

    @Test
    public void testRedirectToAdminAuth_Admin() throws Exception {
        MockHttpSession session = new MockHttpSession();
        when(logic.isAdmin(session)).thenReturn(true);

        mockMvc.perform(get("/users/showAll").session(session))
                .andExpect(status().isOk())
                .andExpect(view().name("users/adminAuth"));
    }


    @Test
    public void testAddUser() throws Exception {
        Map<String, String> newUser = new HashMap<>();
        newUser.put("name", "John Doe");
        newUser.put("email", "john@example.com");
        newUser.put("password", "password");

        mockMvc.perform(post("/users/add").param("name", "John Doe")
                .param("email", "john@example.com")
                .param("password", "password"))
                .andExpect(status().isCreated())
                .andExpect(view().name("users/addedUser.html"));
    }

    @Test
    public void testLogin_UserNotFound() throws Exception {
        when(userRepo.findByEmail("john@example.com")).thenReturn(List.of());

        mockMvc.perform(post("/login").param("email", "john@example.com")
                .param("password", "password"))
                .andExpect(status().isNotFound())
                .andExpect(view().name("HomePage/login.html"));
    }



    @Test
    public void testGetLoginPage() throws Exception {
        mockMvc.perform(get("/login"))
                .andExpect(status().isOk())
                .andExpect(view().name("HomePage/login.html"));
    }

}