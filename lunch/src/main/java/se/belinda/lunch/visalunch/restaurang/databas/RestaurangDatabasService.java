package se.belinda.lunch.visalunch.restaurang.databas;

public class RestaurangDatabasService {

    private final RestaurangRepository restaurangRepository;

    public RestaurangDatabasService(RestaurangRepository restaurangRepository) {
        this.restaurangRepository = restaurangRepository;
    }

    public RestaurangEntitet hamtaRestaurang(Long id) {
        return restaurangRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Restaurangen med id " + id + " hittades inte"));
    }
}
