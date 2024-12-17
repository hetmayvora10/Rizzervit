package com.cmpt276.cinepass;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.junit.jupiter.api.Test;

import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PerformanceTests {

    private static final String BASE_URL = "http://localhost:8080";

    @Test
    public void testHomePagePerformance() throws IOException {
        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(BASE_URL + "/home");
            long startTime = System.currentTimeMillis();
            HttpResponse response = httpClient.execute(request);
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;

            assertEquals(200, response.getStatusLine().getStatusCode());
            System.out.println("Home page load time: " + duration + " ms");
        }
    }

    @Test
    public void testMoviesPagePerformance() throws IOException {
        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(BASE_URL + "/movies/showAll");
            long startTime = System.currentTimeMillis();
            HttpResponse response = httpClient.execute(request);
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;


            assertEquals(200, response.getStatusLine().getStatusCode());
            System.out.println("Movies page load time: " + duration + " ms");
        }
    }

    @Test
    public void testConcertsPagePerformance() throws IOException {
        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(BASE_URL + "/concerts/showAll");
            long startTime = System.currentTimeMillis();
            HttpResponse response = httpClient.execute(request);
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;

            assertEquals(200, response.getStatusLine().getStatusCode());
            System.out.println("Concerts page load time: " + duration + " ms");
        }
    }

    @Test
    public void testSportsPagePerformance() throws IOException {
        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(BASE_URL + "/sports/showAll");
            long startTime = System.currentTimeMillis();
            HttpResponse response = httpClient.execute(request);
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;

            assertEquals(200, response.getStatusLine().getStatusCode());
            System.out.println("Sports page load time: " + duration + " ms");
        }
    }


    @Test
    public void testLoginPagePerformance() throws IOException {
        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(BASE_URL + "/login");
            long startTime = System.currentTimeMillis();
            HttpResponse response = httpClient.execute(request);
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;

            assertEquals(200, response.getStatusLine().getStatusCode());
            System.out.println("Home page load time: " + duration + " ms");
        }
    }

    @Test
    public void testSignupPagePerformance() throws IOException {
        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(BASE_URL + "/signup.html");
            long startTime = System.currentTimeMillis();
            HttpResponse response = httpClient.execute(request);
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;

            assertEquals(200, response.getStatusLine().getStatusCode());
            System.out.println("Home page load time: " + duration + " ms");
        }
    }

    @Test
    public void testContactUsPagePerformance() throws IOException {
        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(BASE_URL + "/contactUs.html");
            long startTime = System.currentTimeMillis();
            HttpResponse response = httpClient.execute(request);
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;

            assertEquals(200, response.getStatusLine().getStatusCode());
            System.out.println("Home page load time: " + duration + " ms");
        }
    }

    @Test
    public void testAboutPagePerformance() throws IOException {
        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(BASE_URL + "/about.html");
            long startTime = System.currentTimeMillis();
            HttpResponse response = httpClient.execute(request);
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;

            assertEquals(200, response.getStatusLine().getStatusCode());
            System.out.println("Home page load time: " + duration + " ms");
        }
    }





}