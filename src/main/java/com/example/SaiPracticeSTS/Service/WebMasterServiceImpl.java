package com.example.SaiPracticeSTS.Service;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.example.SaiPracticeSTS.Entity.StdRegisterEntity;
import com.example.SaiPracticeSTS.Entity.WebMasterEntity;
import com.example.SaiPracticeSTS.Repository.WebMasterRepository;

@Service
public class WebMasterServiceImpl implements WebMasterService {

    @Autowired
    private WebMasterRepository webMasterRepository;

    @Override
    public void saveApplication(WebMasterEntity webMaster) {
        webMasterRepository.save(webMaster);
    }
    
    @Override
    public WebMasterEntity getApplicationByUser(StdRegisterEntity student) {
        return webMasterRepository
                .findByStdRegister(student)
                .orElse(null);
    }
}