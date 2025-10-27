package se.belinda.lunch.visalunch.restaurang;
import org.springframework.stereotype.Service;
import se.belinda.lunch.visalunch.lunchparsing.LunchParser;
import se.belinda.lunch.visalunch.lunchparsing.LunchParserFactory;
import se.belinda.lunch.visalunch.lunch.LunchInformation;
import se.belinda.lunch.visalunch.lunchparsing.LunchParsingConfig;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class RestaurangService {

    private final List<RestaurangDTO> restauranger = List.of(
            new RestaurangDTO(
                    "Gourmet Blå",
                    "https://www.gavlekonserthus.se/restaurang/lunch/",
                    new LunchParsingConfig(
                            "div.lunch-days",
                            "h3",
                            "p"
                    )
            )
    );

    private final LunchParserFactory lunchParserFactory;

    public RestaurangService(LunchParserFactory lunchParserFactory) {
        this.lunchParserFactory = lunchParserFactory;
    }

    public List<LunchInformation> hamtaLuncherForStad(String stad) throws IOException {
        List<LunchInformation> allLunchInformation = new ArrayList<>();

        if (!stad.equalsIgnoreCase("Gavle"))
            throw new RuntimeException("Stad finns inte!!!!");

        for (RestaurangDTO restaurangDTO : restauranger) {
            LunchParser parser = lunchParserFactory.getParser(restaurangDTO);

            LunchInformation lunchInformation = parser.parseLunchData(restaurangDTO);
            if (lunchInformation != null) {
                allLunchInformation.add(lunchInformation);
            }
        }
        return allLunchInformation;
    }
}


//Gör ett anrop till gourmet blå
//https://www.gavlekonserthus.se/restaurang/lunch/
//spara resultatet som en sträng
//RestClient defaultClient = RestClient.create();

//var rådata = defaultClient
//        .get()
//        .uri("https://www.gavlekonserthus.se/restaurang/lunch/")
//        .retrieve()
//        .body(String.class);

//System.out.println(rådata);

/*
* //Exempel med record
        elements.forEach(element -> {
            new LunchRecord(null,null);

            //Och med recordbuilder
            LunchRecordBuilder.builder()
                    .datum("2024-03-23")
                    .build();

        });
*
*
* */