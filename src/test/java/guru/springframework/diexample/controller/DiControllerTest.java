package guru.springframework.diexample.controller;

import guru.springframework.diexample.database.DataStore;
import guru.springframework.diexample.database.DiDataStore;
import guru.springframework.diexample.repositories.DiRepoImpl;
import guru.springframework.diexample.repositories.Repo;
import guru.springframework.diexample.service.DiService;
import guru.springframework.diexample.service.DiServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DiControllerTest {

    private DiController diController;
    private DiService diService;
    private Repo diRepo;
    private DataStore diDataStore;

    @BeforeEach
    void setUp() {
        diDataStore = new DiDataStore("testUser", "testPassword", "testUrl");
        diRepo = new DiRepoImpl(diDataStore);
        diService = new DiServiceImpl(diRepo);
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
