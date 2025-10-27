package se.belinda.lunch.visalunch.lunchparsing;

public class LunchParsingConfig {
    private String containerSelector;
    private String tagTitel;
    private String tagBeskrivning;

    public LunchParsingConfig(String containerSelector, String tagDate, String tagDish) {
        this.containerSelector = containerSelector;
        this.tagTitel = tagDate;
        this.tagBeskrivning = tagDish;
    }

    public String getContainerSelector() {
        return containerSelector;
    }

    public void setContainerSelector(String containerSelector) {
        this.containerSelector = containerSelector;
    }

    public String getTagTitel() {
        return tagTitel;
    }

    public void setTagTitel(String tagTitel) {
        this.tagTitel = tagTitel;
    }

    public String getTagBeskrivning() {
        return tagBeskrivning;
    }

    public void setTagBeskrivning(String tagBeskrivning) {
        this.tagBeskrivning = tagBeskrivning;
    }

//    public Boolean getIsWeeklyMenu() {
//        return isWeeklyMenu;
//    }
//
//    public void setIsWeeklyMenu(Boolean isWeeklyMenu) {
//        this.isWeeklyMenu = isWeeklyMenu;
//    }
}
