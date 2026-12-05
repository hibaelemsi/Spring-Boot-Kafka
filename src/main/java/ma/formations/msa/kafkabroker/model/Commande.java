package ma.formations.msa.kafkabroker.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Commande {

    private String id;
    private String produit;
    private Integer quantite;

}