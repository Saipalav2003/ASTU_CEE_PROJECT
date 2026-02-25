package com.example.SaiPracticeSTS.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.SaiPracticeSTS.Entity.StdRegisterEntity;
import com.example.SaiPracticeSTS.Entity.WebMasterEntity;

@Repository
public interface WebMasterRepository extends JpaRepository<WebMasterEntity, Long> {
	
	Optional<WebMasterEntity> findByStdRegister(StdRegisterEntity stdRegister);
	
	Optional<WebMasterEntity> findByApplicationNo(Long applicationNo);
}