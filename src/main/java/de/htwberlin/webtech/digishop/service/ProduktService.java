package de.htwberlin.webtech.digishop.service;

import de.htwberlin.webtech.digishop.model.Produkt;
import de.htwberlin.webtech.digishop.persistence.ProduktRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProduktService {

    private final ProduktRepository repository;

    public ProduktService(ProduktRepository repository) {
        this.repository = repository;
    }

    public Produkt save(Produkt produkt) {
        return repository.save(produkt);
    }

    public List<Produkt> getAll() {
        final List<Produkt> produkte = new ArrayList<>();
        repository.findAll().forEach(produkte::add);
        return produkte;
    }
}
