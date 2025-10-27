package se.belinda.lunch.visalunch.stad.databas;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StadDatabasService {

    private final StadRepository stadRepository;

    public StadDatabasService(StadRepository stadRepository)
    {
        this.stadRepository = stadRepository;
    }

    // Save operation
    public StadEntitet sparaStad(StadEntitet stadEntitet)
    {
        //gör en massa saker
        return stadRepository.save(stadEntitet);
    }

    // Read operation
    public List<StadEntitet> hamtaStadLista()
    {
        return (List<StadEntitet>) stadRepository.findAll();
    }
    // Update operation

    // Delete operation
    public void taBortAllaStader() {
        stadRepository.deleteAll();
    }


}
