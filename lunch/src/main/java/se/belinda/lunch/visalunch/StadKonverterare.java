package se.belinda.lunch.visalunch;

import se.belinda.lunch.visalunch.stad.databas.StadEntitet;
import se.belinda.lunch.visalunch.stad.dto.StadDTO;

public class StadKonverterare {
    public static StadEntitet konverteraStadDTOtillEntitet(StadDTO stadDTO) {
        var stadEntitet = new StadEntitet();
        stadEntitet.setNamn(stadDTO.namn());

        return stadEntitet;
    }

    public static StadDTO konverteraStadEntitetTillDTO(StadEntitet stadEntitet) {
        return new StadDTO(stadEntitet.getNamn());
    }
}
