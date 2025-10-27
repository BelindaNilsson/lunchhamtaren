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

@Component("genericParser")
public class GenericLunchParser implements LunchParser {
    private final String UNKNOWN_DAY = "Okänd dag";

    @Override
    public LunchInformation parseLunchData(RestaurangDTO restaurangDTO) throws IOException {
        LunchInformation lunchInformation = new LunchInformation();
        lunchInformation.setRestaurang(restaurangDTO.getNamn());
        lunchInformation.luncher = new ArrayList<>();

        Document doc = Jsoup.connect(restaurangDTO.getUrl()).get();

            Elements elements = doc.select(restaurangDTO.getLunchParsingConfig().getContainerSelector() + " > *");
            String currentDate = "Okänd dag";

            for (Element element : elements) {
                if (element.tagName().equals(restaurangDTO.getLunchParsingConfig().getTagTitel())) {
                    currentDate = element.text();
                } else if (element.tagName().equals(restaurangDTO.getLunchParsingConfig().getTagBeskrivning())) {
                    LunchDTO lunchDTO = new LunchDTO();
                    lunchDTO.setTitel(currentDate);
                    lunchDTO.setBeskrivning(element.text());
                    lunchInformation.luncher.add(lunchDTO);
                }
            }

        return lunchInformation;
    }
}
