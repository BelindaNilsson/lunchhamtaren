package se.belinda.lunch.visalunch.lunch;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import se.belinda.lunch.visalunch.restaurang.RestaurangService;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;

@RestController
@RequestMapping("/lunch")
public class LunchController {

    //@Autowired
    private final RestaurangService restaurangService;

    public LunchController(RestaurangService restaurangService) {
        this.restaurangService = restaurangService;
    }

    @CrossOrigin(origins = "http://localhost:5173")
    @GetMapping("/gavle")
    public String visaLunchGavle() throws IOException {
        String stad = "Gavle";
        var hittadeLuncher = restaurangService.hamtaLuncherForStad(stad);

        ObjectMapper objectMapper = new ObjectMapper();

        String lunch = objectMapper.writeValueAsString(hittadeLuncher);

        return lunch;
    }
}
