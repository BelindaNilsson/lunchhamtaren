package se.belinda.lunch.visalunch.stad;

import org.springframework.stereotype.Service;
import se.belinda.lunch.visalunch.StadKonverterare;
import se.belinda.lunch.visalunch.stad.databas.StadDatabasService;
import se.belinda.lunch.visalunch.stad.dto.StadDTO;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StadService {
    private final StadDatabasService stadDatabasService;

    public StadService(StadDatabasService stadDatabasService) {
        this.stadDatabasService = stadDatabasService;
    }

    public void sparaStad(StadDTO stadDTO) {
        var stadEntitet = StadKonverterare.konverteraStadDTOtillEntitet(stadDTO);
        stadDatabasService.sparaStad(stadEntitet);
    }

    public List<StadDTO> hamtaStadLista() {
        var stadEntitetLista = stadDatabasService.hamtaStadLista();

        var stadDtoLista = stadEntitetLista.stream()
                .map(StadKonverterare::konverteraStadEntitetTillDTO)
                .collect(Collectors.toList());

        return stadDtoLista;
    }

    public void taBortAllaStader() {
        stadDatabasService.taBortAllaStader();
    }
}
