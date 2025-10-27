package se.belinda.lunch.visalunch.restaurang.databas;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RestaurangRepository extends CrudRepository<RestaurangEntitet, Long> {
}
