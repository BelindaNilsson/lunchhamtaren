package se.belinda.lunch;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import se.belinda.lunch.visalunch.lunch.LunchInformation;
import se.belinda.lunch.visalunch.stad.dto.StadDTO;

import java.util.Arrays;
import java.util.List;

public class LunchSteps {
    @LocalServerPort
    private int port;
    private final RestTemplate restTemplate;
    private ResponseEntity<List<StadDTO>> stadlista;
    private ResponseEntity<List<LunchInformation>> lunchlista;

    public LunchSteps() {
        this.restTemplate = new RestTemplate();
    }

    @Given("Inga städer finns sparade")
    public void ingaStäderFinnsSparade() {
        String url = "http://localhost:" + port + "/v1/stad"; // Dynamisk port
        restTemplate.delete(url);
    }

    @When("jag listar alla städer")
    public void jagListarAllaStäder() {
        String url = "http://localhost:" + port + "/v1/stad"; // Dynamisk port
        ResponseEntity<StadDTO[]> response = restTemplate.getForEntity(url, StadDTO[].class);

        // Konvertera arrayen till en lista
        this.stadlista = new ResponseEntity<>(
                Arrays.asList(response.getBody()), response.getStatusCode());
    }

    @Then("ska listan vara tom")
    public void skaListanVaraTom() {
        assert this.stadlista.getBody().equals("[]");
    }

    @When("jag lägger till {string} och sparar")
    public void jagLäggerTillOchSparar(String stadNamn) {
        String url = "http://localhost:" + port + "/v1/stad"; // Dynamisk port

        StadDTO stadDTO = new StadDTO(stadNamn);

        restTemplate.postForEntity(url, stadDTO, String.class);
    }

    @Then("ska en lista med {int} stad och den staden heter {string}")
    public void skaEnListaMedStadOchDenStadenHeter(int antal, String stadNamn) {
        assert this.stadlista.getBody().contains(stadNamn);
        assert this.stadlista.getBody().contains(String.valueOf(antal));
    }

    @Given("inga restauranger finns registrerade för {string}")
    public void ingaRestaurangerFinnsRegistreradeFör(String stad) {
        String url = "http://localhost:" + port + "/lunch/" + stad;
        restTemplate.delete(url);
    }

    @When("anrop görs för att hämta luncher som finns i {string} datum {string}")
    public void anropGörsFörAttHämtaLuncherSomFinnsIDatum(String stad, String datum) {
        String url = "http://localhost:" + port + "/lunch/" + stad + "?datum=" + datum;
        ResponseEntity<LunchInformation[]> response = restTemplate.getForEntity(url, LunchInformation[].class);

        List<LunchInformation> lunchInformationList = Arrays.asList(response.getBody());
    }

    @Then("ska en tom lista på dagens luncher visas")
    public void skaEnTomListaPåDagensLuncherVisas() {
        assert this.lunchlista.getBody().isEmpty();
    }
}
