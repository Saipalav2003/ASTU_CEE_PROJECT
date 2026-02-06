package com.example.SaiPracticeSTS.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.SaiPracticeSTS.Entity.StdRegisterEntity;

public interface StdRegisterRepository extends JpaRepository<StdRegisterEntity, Long> {

	boolean existsByEmail(String email);
    boolean existsByMobile(String mobile);
    
    boolean existsByEmailOrMobile(String email, String mobile);
    
    Optional<StdRegisterEntity> findTopByOrderByApplicationNoDesc();
    
    Optional<StdRegisterEntity> 
    findByEmailOrMobileOrApplicationNoAndPassword(
        String email,
        String mobile,
        Long applicationNo,
        String password
    );
    
    @Query("SELECT MAX(s.applicationNo) FROM StdRegisterEntity s")
    Long findMaxApplicationNo();
}
