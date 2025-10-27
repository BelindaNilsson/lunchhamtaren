package se.belinda.lunch.visalunch.lunchparsing;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Component;
import se.belinda.lunch.visalunch.lunch.LunchDTO;
import se.belinda.lunch.visalunch.lunch.LunchInformation;
import se.belinda.lunch.visalunch.restaurang.RestaurangDTO;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component("brandaBockenParser")
public class BrandaBockenParser implements LunchParser {

    @Override
    public LunchInformation parseLunchData(RestaurangDTO restaurangDTO) throws IOException {
        var lunchInformation = new LunchInformation();
        lunchInformation.setRestaurang(restaurangDTO.getNamn());
        lunchInformation.luncher = new ArrayList<>();


        Document doc = Jsoup.connect(restaurangDTO.getUrl()).get();
        Elements elements = doc.select(restaurangDTO.getLunchParsingConfig().getContainerSelector() + " > *");

        Element relevantContainer = null;
        for (Element el : elements) {
            if (el.text().toUpperCase().contains("LUNCHMENY VECKA")) {
                relevantContainer = el;
                break;
            }
        }

        if (relevantContainer != null) {
            String[] blocks = relevantContainer.html().split("(?i)<br>\\s*<br>");

            for (int i = 0; i < blocks.length; i++) {
                String block = blocks[i];

                List<String> lines = Arrays.stream(block.split("(?i)<br>"))
                        .map(line -> Jsoup.parse(line).text().trim())
                        .filter(text -> !text.isEmpty())
                        .toList();

                if (lines.size() >= 2) {
                    LunchDTO lunchDTO = new LunchDTO();
                    lunchDTO.setTitel(lines.get(0));
                    lunchDTO.setBeskrivning(lines.get(1));
                    lunchInformation.luncher.add(lunchDTO);
                } else {
                    System.out.println("⚠️ Ofullständig rätt hittades: " + lines);
                }
            }
        }

        return lunchInformation;
    }
}

