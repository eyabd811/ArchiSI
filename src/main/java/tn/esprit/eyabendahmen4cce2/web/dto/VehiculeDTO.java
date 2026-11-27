package tn.esprit.eyabendahmen4cce2.web.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class VehiculeDTO {
    // les champs may9al9ouch aadi nahjem na9es w nzid
    private String immatriculation;
    private String marque;
    private String modele;
    private BigDecimal tarifJournalier;
    private  String nomAgence;

}
