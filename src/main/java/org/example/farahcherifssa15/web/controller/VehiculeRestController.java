package org.example.farahcherifssa15.web.controller;

import lombok.RequiredArgsConstructor;
import org.example.farahcherifssa15.domain.Vehicule;
import org.example.farahcherifssa15.service.IVehiculeService;
import org.example.farahcherifssa15.web.dto.VehiculeResponseDto;
import org.springframework.web.bind.annotation.*;

@RequestMapping("vehicules")
@RestController
@RequiredArgsConstructor
public class VehiculeRestController {

    private final IVehiculeService vehiculeService;
    @PostMapping
    public Vehicule createVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.createVehicule(vehicule);
    }
    @GetMapping("/id")
    public Vehicule getVehiculeById(@PathVariable Long id) {
        return vehiculeService.getVehiculeById(id);
    }

    @GetMapping("/dto/id")
    public VehiculeResponseDto getVehiculeDtoById(@PathVariable Long id) {
        return vehiculeService.getVehiculeDto(id);
    }

    @PutMapping("assign/{idVehicule}/{idAgence}")
    public Vehicule assignVehiculeToAgence(@PathVariable Long idAgence, @PathVariable Long idVehicule) {
        return vehiculeService.assignVehiculeToAgence(idAgence,idVehicule);
    }
    @PutMapping("/{idAgence}")
    public Vehicule assignedAgence(@RequestBody Vehicule vehicule,@PathVariable Long idAgence) {
        return vehiculeService.assignedAgence(vehicule,idAgence);
    }

    @PutMapping("/{idVehicule}/equipements/{idEquipement}")
    public Vehicule assignVehiculeToEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.assignVehiculeToEquipement(idVehicule,idEquipement);
    }

    @PutMapping("/{idVehicule}/{idAgence}")
    public Vehicule unassignedAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeService.unassignedAgence(idAgence,idVehicule);
    }
    @PutMapping("/{idVehicule}/equipements/{idEquipement}/unassign")
    public Vehicule unassignedEquipement(Long idVehicule, Long idEquipement) {
        return vehiculeService.unassignedEquipement(idEquipement,idVehicule);
    }

    @PostMapping("/{idAgence}")
    public Vehicule addVehiculeWithEquipementAssignToAgence(@RequestBody Vehicule vehicule,
                                                            @PathVariable Long idAgence) {
        return vehiculeService.addVehiculeWithEquipementAssignToAgence(vehicule, idAgence);
    }




    }
