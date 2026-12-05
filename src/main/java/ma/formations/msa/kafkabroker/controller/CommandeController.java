package ma.formations.msa.kafkabroker.controller;

import lombok.RequiredArgsConstructor;
import ma.formations.msa.kafkabroker.model.Commande;
import ma.formations.msa.kafkabroker.producer.CommandeProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/commandes")
@RequiredArgsConstructor
public class CommandeController {

    private final CommandeProducer producer;

    @PostMapping
    public ResponseEntity<String> creerCommande(
            @RequestBody Commande commande) {

        producer.envoyerCommande(commande);

        return ResponseEntity.ok("Commande envoyée");
    }
}