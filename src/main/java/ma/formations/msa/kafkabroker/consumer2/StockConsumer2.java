package ma.formations.msa.kafkabroker.consumer2;

import lombok.extern.slf4j.Slf4j;
import ma.formations.msa.kafkabroker.model.Commande;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class StockConsumer2 {

    @KafkaListener(topics = "commandes", groupId = "stock-group")
    public void recevoir(Commande commande) {

        log.info("Serveur Stock 2: {}", commande.getProduit());

    }
}