package se.belinda.lunch.visalunch.lunch;

public class LunchDTO {
    //Datum för daglig lunch och rättens namn för veckomeny
    private String titel;
    //Beskrivning av rätten / tillbehör
    // FIXME: Utöka modell för att kunna hantera flera olika menyer efter behov
    private String beskrivning;

    public String getTitel() {
        return titel;
    }

    public String getBeskrivning() {
        return beskrivning;
    }

    public void setTitel(String titel) {
        this.titel = titel;
    }

    public void setBeskrivning(String beskrivning) {
        this.beskrivning = beskrivning;
    }
}
