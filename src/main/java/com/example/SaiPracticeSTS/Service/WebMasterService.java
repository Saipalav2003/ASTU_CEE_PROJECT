package com.example.SaiPracticeSTS.Service;

import com.example.SaiPracticeSTS.Entity.StdRegisterEntity;
import com.example.SaiPracticeSTS.Entity.WebMasterEntity;

public interface WebMasterService {

    void saveApplication(WebMasterEntity webMaster);
    
    WebMasterEntity getApplicationByUser(StdRegisterEntity user);

}