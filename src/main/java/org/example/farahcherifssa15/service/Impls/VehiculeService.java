package org.example.farahcherifssa15.service.Impls;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.example.farahcherifssa15.domain.Agence;
import org.example.farahcherifssa15.domain.Equipement;
import org.example.farahcherifssa15.domain.Vehicule;
import org.example.farahcherifssa15.repository.IAgenceRepository;
import org.example.farahcherifssa15.repository.IEquipementRepository;
import org.example.farahcherifssa15.repository.IVehiculeRepository;
import org.example.farahcherifssa15.service.IVehiculeService;
import org.example.farahcherifssa15.web.dto.VehiculeResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;
@RequiredArgsConstructor
@Service
public class VehiculeService implements IVehiculeService {


    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;
    @Override
    public Vehicule createVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule getVehicule(Long id) {
        return (Vehicule) vehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public Vehicule updateVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehicule(Long id) {
        vehiculeRepository.deleteById(id);

    }
    @Override
    public List<Vehicule> getVehicules() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule getVehiculeById(Long id) {
        return vehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public Vehicule assignVehiculeToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = getVehiculeById(idVehicule);
        Agence agence = agenceRepository.findById(idAgence).orElse(null);
        if(vehicule!=null && agence!=null){
            //affectation du vehicule à l'agence
            vehicule.setAgence(agence);
        }
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule assignedAgence(Vehicule vehicule, Long idAgence) {
        Agence agence = agenceRepository.findById(idAgence).orElse(null);
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule assignVehiculeToEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = getVehiculeById(idVehicule);
        Equipement equipement=equipementRepository.findById(idEquipement).orElse(null);
        if(vehicule!=null && equipement!=null){
            //Affectation de l'équipement au vehicule
            vehicule.getEquipements().add(equipement);
        }
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignedAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = getVehiculeById(idVehicule);
        Agence agence = agenceRepository.findById(idAgence).orElse(null);
        if(vehicule!=null && agence!=null){
            //affectation du vehicule à l'agence
            vehicule.setAgence(null);
        }
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignedEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = getVehiculeById(idVehicule);
        Equipement equipement=equipementRepository.findById(idEquipement).orElse(null);
        if(vehicule!=null && equipement!=null){
            //Affectation de l'équipement au vehicule
            vehicule.getEquipements().remove(equipement);
        }
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule addVehiculeWithEquipementAssignToAgence(Vehicule vehicule, Long idAgence) {
        Agence agence = agenceRepository.findById(idAgence).orElse(null);
        if(agence!=null){
            vehicule.setAgence(agence);
        }
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public VehiculeResponseDto toDto(Vehicule vehicule) {
        VehiculeResponseDto vehiculeResponseDto = new VehiculeResponseDto();
        vehiculeResponseDto.setIdVehicule(vehicule.getIdVehicule());
        vehiculeResponseDto.setImmatriculation(vehicule.getImmatriculation());
        vehiculeResponseDto.setMarque(vehicule.getMarque());
        vehiculeResponseDto.setModele(vehicule.getModele());
        vehiculeResponseDto.setCategorie(vehicule.getCategorie());
        vehiculeResponseDto.setTarifjournalier(vehicule.getTarifJournalier());
        vehiculeResponseDto.setNomAgence(vehicule.getAgence().getNom());
        return vehiculeResponseDto;
    }

    @Override
    public VehiculeResponseDto getVehiculeDto(Long id) {
        Vehicule vehicule = vehiculeRepository.findById(id).orElse(null);
        return toDto(vehicule);
    }


}
