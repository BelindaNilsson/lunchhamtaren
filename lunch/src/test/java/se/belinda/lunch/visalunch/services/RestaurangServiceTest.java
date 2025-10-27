package se.belinda.lunch.visalunch.services;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import se.belinda.lunch.visalunch.restaurang.RestaurangService;

@SpringBootTest
class RestaurangServiceTest {

    @Autowired
    private RestaurangService restaurangService;

    @Test
    void hamtaLuncherForStad() throws Exception {

        var actual = restaurangService.hamtaLuncherForStad("Gävle");


    }
}