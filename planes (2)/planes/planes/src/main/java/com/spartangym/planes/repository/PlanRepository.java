package com.spartangym.planes.repository;

import com.spartangym.planes.model.Plan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlanRepository extends JpaRepository<Plan, Integer> {

    Optional<Plan> findByNombreIgnoreCase(String nombre);

    List<Plan> findByEstadoIgnoreCase(String estado);
}