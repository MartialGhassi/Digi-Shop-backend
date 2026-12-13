package de.htwberlin.webtech.digishop.web;

import de.htwberlin.webtech.digishop.model.Produkt;
import de.htwberlin.webtech.digishop.service.ProduktService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin(origins = {
        "http://localhost:5173",
        "https://digi-shop-frontend.onrender.com"
})
@RestController
public class ProduktController {

    private final ProduktService service;

    public ProduktController(ProduktService service) {
        this.service = service;
    }

    @GetMapping("/api/produkte")
    public ResponseEntity<List<Produkt>> getProdukte() {
        return ResponseEntity.ok(service.getAll());
    }

    @PostMapping("/api/produkte")
    public ResponseEntity<Produkt> createProdukt(@Valid @RequestBody Produkt produkt) {
        final Produkt gespeichert = service.save(produkt);
        return ResponseEntity.status(HttpStatus.CREATED).body(gespeichert);
    }
}
