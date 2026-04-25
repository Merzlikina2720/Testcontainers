package ru.netology.springBootDemo;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class IntegrationTest {


    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void testDevProfile() {
        String url = "http://localhost:8080/profile";
        String response = restTemplate.getForObject(url, String.class);
        assertEquals("Current profile is dev", response);
    }

    @Test
    void testProductionProfile() {
        String url = "http://localhost:8081/profile";
        String response = restTemplate.getForObject(url, String.class);
        assertEquals("Current profile is production", response);
    }
}