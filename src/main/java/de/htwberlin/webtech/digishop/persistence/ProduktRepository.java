package de.htwberlin.webtech.digishop.persistence;

import de.htwberlin.webtech.digishop.model.Produkt;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

/** CrudRepository liefert save, findAll, findById, deleteById usw. automatisch. */
@Repository
public interface ProduktRepository extends CrudRepository<Produkt, Long> {
}
