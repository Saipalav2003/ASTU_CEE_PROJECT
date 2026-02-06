package com.example.SaiPracticeSTS.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SaiPracticeSTS.Entity.StdRegisterEntity;
import com.example.SaiPracticeSTS.Entity.WebMasterEntity;

public interface WebMasterRepository extends JpaRepository<WebMasterEntity, Long> {
	
	Optional<WebMasterEntity> findByStdRegister(StdRegisterEntity stdRegister);
}