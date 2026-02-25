package com.example.SaiPracticeSTS.Service;

import java.util.Optional;

import org.springframework.web.multipart.MultipartFile;

import com.example.SaiPracticeSTS.Entity.StdRegisterEntity;
import com.example.SaiPracticeSTS.Entity.WebMasterEntity;

public interface WebMasterService {

    void saveApplication(WebMasterEntity webMaster);
    
    WebMasterEntity getApplicationByUser(StdRegisterEntity user);
    
    Optional<WebMasterEntity> findByApplicationNo(Long applicationNo); 
    
    void updateApplication(
            Long applicationNo,
            WebMasterEntity webMaster,
            MultipartFile photo,
            MultipartFile signature,
            StdRegisterEntity user
    );

}