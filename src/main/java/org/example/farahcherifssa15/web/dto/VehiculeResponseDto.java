package org.example.farahcherifssa15.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.farahcherifssa15.domain.CategorieVehicule;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehiculeResponseDto {
    Long idVehicule;
    String immatriculation;
    String marque;
    String modele;
    CategorieVehicule categorie;
    BigDecimal tarifjournalier;
    String nomAgence;


}
