package com.espe.hardware_inventory.repository;

import com.espe.hardware_inventory.entity.HardwareEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HardwareRepository extends JpaRepository<HardwareEntity, Long> {
}