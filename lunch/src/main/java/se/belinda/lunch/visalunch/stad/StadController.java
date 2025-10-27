package se.belinda.lunch.visalunch.stad;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.belinda.lunch.visalunch.stad.dto.StadDTO;

import java.util.List;

@RestController
@RequestMapping("/v1/stad")
public class StadController {


    private StadService stadService;
    ObjectMapper objectMapper = new ObjectMapper();


    public StadController(StadService stadService) {
        this.stadService = stadService;
    }

    //ResponseEntity med en lista på stadDTO istället för sträng. Builder property?
    @GetMapping
    public ResponseEntity<List<StadDTO>> sökStäder() throws JsonProcessingException {

        ObjectMapper objectMapper = new ObjectMapper();

        var allaStäder = stadService.hamtaStadLista();

        return ResponseEntity.ok(allaStäder);
    }

    @PostMapping
    public String sparaStad(@RequestBody StadDTO stadDTO) throws JsonProcessingException {

        stadService.sparaStad(stadDTO);

        return objectMapper.writeValueAsString(stadDTO);
        //return stadDatabasService.sparaStad();
    }

    @PutMapping("/{id}")
    public String UppdateraStad() {
        return null;
    }

    @DeleteMapping
    public void taBortAllaStader() {
        stadService.taBortAllaStader();
    }


//    @GetMapping("/lunch/gavle")
//    public String visaLunchGavle() throws IOException {
//        var hittadeLuncher = restaurangService.hamtaLuncherForStad("Gavle");
//
//        ObjectMapper objectMapper = new ObjectMapper();
//
//        String lunch = objectMapper.writeValueAsString(hittadeLuncher);
//
//        return lunch;
//
//    }
}
