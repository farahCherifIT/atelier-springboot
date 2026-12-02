package org.example.farahcherifssa15.repository;

import org.example.farahcherifssa15.domain.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



public interface IVehiculeRepository extends JpaRepository<Vehicule,Long> {

}
