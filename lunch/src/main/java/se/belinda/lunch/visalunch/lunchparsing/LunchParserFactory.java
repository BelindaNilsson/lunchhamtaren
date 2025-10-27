package se.belinda.lunch.visalunch.lunchparsing;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import se.belinda.lunch.visalunch.restaurang.RestaurangDTO;

import java.util.HashMap;
import java.util.Map;

@Component
public class LunchParserFactory {

    private final Map<String, LunchParser> parsers;

    @Autowired
    public LunchParserFactory(
            @Qualifier("genericParser") LunchParser genericParser,
            @Qualifier("brandaBockenParser") LunchParser brandaBockenParser
    ) {
        parsers = new HashMap<>();
        parsers.put("Brända Bocken", brandaBockenParser);
        parsers.put("default", genericParser);
    }

    public LunchParser getParser(RestaurangDTO restaurangDTO) {
        return parsers.getOrDefault(restaurangDTO.getNamn(), parsers.get("default"));
    }
}

