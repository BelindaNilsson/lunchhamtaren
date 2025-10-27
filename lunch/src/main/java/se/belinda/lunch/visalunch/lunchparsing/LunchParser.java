package se.belinda.lunch.visalunch.lunchparsing;

import se.belinda.lunch.visalunch.lunch.LunchInformation;
import se.belinda.lunch.visalunch.restaurang.RestaurangDTO;

import java.io.IOException;

public interface LunchParser {
    LunchInformation parseLunchData(RestaurangDTO restaurangDTO) throws IOException;
}
