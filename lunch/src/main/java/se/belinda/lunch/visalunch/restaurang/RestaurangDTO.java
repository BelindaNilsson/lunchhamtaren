package se.belinda.lunch.visalunch.restaurang;

import se.belinda.lunch.visalunch.lunchparsing.LunchParsingConfig;

public class RestaurangDTO {
    private String namn;
    private String url;
    private LunchParsingConfig lunchParsingConfig;

    public RestaurangDTO(String namn, String url, LunchParsingConfig lunchParsingConfig) {
        this.namn = namn;
        this.url = url;
        this.lunchParsingConfig = lunchParsingConfig;
    }

    public String getNamn() {
        return namn;
    }

    public void setNamn(String namn) {
        this.namn = namn;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public LunchParsingConfig getLunchParsingConfig() {
        return lunchParsingConfig;
    }

    public void setLunchParsingConfig(LunchParsingConfig lunchParsingConfig) {
        this.lunchParsingConfig = lunchParsingConfig;
    }
}
