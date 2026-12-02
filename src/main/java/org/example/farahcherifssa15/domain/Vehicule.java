package org.example.farahcherifssa15.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)

public class Vehicule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idVehicule;
    String immatriculation;
    String marque;
    String modele;
    @Enumerated(EnumType.STRING)
    CategorieVehicule categorie;
    BigDecimal tarifJournalier;
    @Enumerated(EnumType.STRING)
    StatutVehicule statut;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    Agence agence;

    @ManyToMany(cascade = CascadeType.PERSIST)
    Set<Equipement> equipements =  new HashSet<>();

    @OneToMany(mappedBy = "vehicule", cascade = CascadeType.PERSIST)
    List<Reservation> reservations = new ArrayList<>();


}
