package se.belinda.lunch.visalunch;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import se.belinda.lunch.visalunch.lunch.LunchController;
import se.belinda.lunch.visalunch.lunch.LunchInformation;
import se.belinda.lunch.visalunch.restaurang.RestaurangService;

import java.io.IOException;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@SpringBootTest
class LunchDTOControllerTest {

    @MockBean
    private RestaurangService restaurangService;

    @Test
    void visaLunch() throws IOException {
        var mincontroller = new LunchController(restaurangService);

        var actual = mincontroller.visaLunchGavle();

        var expected = "Dagens lunchförslag:";

        assertEquals(expected, actual);
    }

    // Returnera ett objekt som är en JSON, konvertera listan till object
    // Skapa upp ett javaobjekt som innehåller, fält som heter luncher som är en lista.
    // Konvertera till en json som blir en jsonsträng. Stoppa in en lista i ett objekt.

    @Test
    protected void tomtOmIngetFinns() throws IOException {
        var mincontroller = new LunchController(restaurangService);

        //Givet inga restauranger finns sparade
        when(restaurangService.hamtaLuncherForStad("Gavle"))
                .thenReturn(Collections.<LunchInformation>emptyList());

        //Så ska svaret vara
        var expected = "{luncher:[]}";
        var actual = mincontroller.visaLunchGavle();

        assertEquals(expected, actual);
    }
}