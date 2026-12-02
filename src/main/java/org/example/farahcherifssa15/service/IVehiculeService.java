package org.example.farahcherifssa15.service;

import org.example.farahcherifssa15.domain.Vehicule;
import org.example.farahcherifssa15.web.dto.VehiculeResponseDto;

import java.util.List;

public interface IVehiculeService {



    Vehicule createVehicule(Vehicule vehicule);
    Vehicule getVehicule(Long id);
    Vehicule updateVehicule(Vehicule vehicule);
    void deleteVehicule(Long id);
    List<Vehicule> getVehicules();
    Vehicule getVehiculeById(Long id);
    Vehicule assignVehiculeToAgence(Long idVehicule, Long idAgence);
    Vehicule assignedAgence(Vehicule vehicule,Long idAgence);
    Vehicule assignVehiculeToEquipement(Long idVehicule, Long idEquipement);
    Vehicule unassignedAgence(Long idVehicule,Long idAgence);
    Vehicule unassignedEquipement(Long idVehicule,Long idEquipement);
    Vehicule addVehiculeWithEquipementAssignToAgence(Vehicule vehicule,Long idAgence);
    VehiculeResponseDto toDto (Vehicule vehicule);
    VehiculeResponseDto getVehiculeDto(Long id);


}
