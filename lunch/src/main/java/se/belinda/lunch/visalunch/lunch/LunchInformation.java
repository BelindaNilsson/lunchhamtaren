package se.belinda.lunch.visalunch.lunch;

import java.util.List;

public class LunchInformation {
    private String restaurang;
    public List<LunchDTO> luncher;

    public String getRestaurang() {
        return restaurang;
    }

    public void setRestaurang(String restaurang) {
        this.restaurang = restaurang;
    }
}
