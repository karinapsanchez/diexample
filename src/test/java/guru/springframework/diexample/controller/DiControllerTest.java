package guru.springframework.diexample.controller;

import guru.springframework.diexample.database.DiDataStore;
import guru.springframework.diexample.repositories.DiRepo;
import guru.springframework.diexample.service.DiService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DiControllerTest {

    private DiController diController;
    private DiService diService;
    private DiRepo diRepo;
    private DiDataStore diDataStore;

    @BeforeEach
    void setUp() {
        diDataStore = new DiDataStore("testUser", "testPassword", "testUrl");
        diRepo = new DiRepo(diDataStore);
        diService = new DiService(diRepo);
        diController = new DiController(diService);
    }

    @Test
    void getGreeting(){
        String expectedGreeting = "Hello World!";
        String actualGreeting = diController.getGreeting();
        assertEquals(expectedGreeting, actualGreeting);
        System.out.println(actualGreeting);

    }

}
