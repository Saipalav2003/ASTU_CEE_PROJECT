package com.example.SaiPracticeSTS.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.SaiPracticeSTS.Entity.StdRegisterEntity;
import com.example.SaiPracticeSTS.Entity.WebMasterEntity;
import com.example.SaiPracticeSTS.Repository.WebMasterRepository;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

@Service
public class WebMasterServiceImpl implements WebMasterService {
	
	private static final String PHOTO_DIR = "uploads/photos/";
    private static final String SIGN_DIR  = "uploads/signatures/";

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
    
    @Override
    public Optional<WebMasterEntity> findByApplicationNo(Long applicationNo) {
        return webMasterRepository.findById(applicationNo);
    }
   
    @Override
    public void updateApplication(
            Long applicationNo,
            WebMasterEntity newData,
            MultipartFile photo,
            MultipartFile signature,
            StdRegisterEntity user
    ) {

        WebMasterEntity dbData = webMasterRepository
                .findByApplicationNo(applicationNo)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        // update fields
        //dbData.setApplicationNo(newData.getApplicationNo());
        if (newData.getCname() != null) {
            dbData.setCname(newData.getCname());
        }
        if (newData.getFathername() != null) {
	    dbData.setFathername(newData.getFathername());
        }
        if (newData.getMothername() != null) {
	    dbData.setMothername(newData.getMothername());
        }
	    if (newData.getDob() != null) {
	    dbData.setDob(newData.getDob());
	    }
	    if (newData.getAge() != null) {
	    dbData.setAge(newData.getAge());
	    }
	    if (newData.getGender() != null) {
	    dbData.setGender(newData.getGender());
	    }
	    if (newData.getPer_resident() != null) {
	    dbData.setPer_resident(newData.getPer_resident());
	    }
	    
	    if (newData.getAddressLine1() != null) {
	    dbData.setAddressLine1(newData.getAddressLine1());
	    }
	    if (newData.getAddressLine2() != null) {
	    dbData.setAddressLine2(newData.getAddressLine2());
	    }
	    if (newData.getAddressLine3() != null) {
	    dbData.setAddressLine3(newData.getAddressLine3());
	    }
	    if (newData.getPincode() != null) {
	    dbData.setPincode(newData.getPincode());
	    }
	    if (newData.getCity() != null) {
	    dbData.setCity(newData.getCity());
	    }
	    if (newData.getDistrict() != null) {
	    dbData.setDistrict(newData.getDistrict());
	    }
	    if (newData.getState() != null) {
	    dbData.setState(newData.getState());
	    }
	    
	    if (newData.getNationality() != null) {
	    dbData.setNationality(newData.getNationality());
	    }
	    if (newData.getSTD_code() != null) {
	    dbData.setSTD_code(newData.getSTD_code());
	    }
	    if (newData.getTelephone_no() != null) {
	    dbData.setTelephone_no(newData.getTelephone_no());
	    }
	    if (newData.getMobile() != null) {
	    dbData.setMobile(newData.getMobile());
	    }
	    if (newData.getEmail() != null) {
	    dbData.setEmail(newData.getEmail());
	    }
	    if (newData.getCategory() != null) {
	    dbData.setCategory(newData.getCategory());
	    }
	    if (newData.getEws() != null) {
	    dbData.setEws(newData.getEws());
	    }
	    if (newData.getObc_sub_category() != null) {
	    dbData.setObc_sub_category(newData.getObc_sub_category());
	    }
	    if (newData.getCge_quota() != null) {
	    dbData.setCge_quota(newData.getCge_quota());
	    }
	    
	    if (newData.getSpecialization_pref1() != null) {
	    dbData.setSpecialization_pref1(newData.getSpecialization_pref1());
	    }
	    if (newData.getSpecialization_pref2() != null) {
	    dbData.setSpecialization_pref2(newData.getSpecialization_pref2());
	    }
	    if (newData.getSpecialization_pref3() != null) {
	    dbData.setSpecialization_pref3(newData.getSpecialization_pref3());
	    }
	    if (newData.getSpecialization_pref4() != null) {
	    dbData.setSpecialization_pref4(newData.getSpecialization_pref4());
	    }
	    if (newData.getSpecialization_pref5() != null) {
	    dbData.setSpecialization_pref5(newData.getSpecialization_pref5());
	    }
	    
	    if (newData.getDiploma_holder_scte() != null) {
	    dbData.setDiploma_holder_scte(newData.getDiploma_holder_scte());
	    }
	    if (newData.getDegree() != null) {
	    dbData.setDegree(newData.getDegree());
	    }
	    if (newData.getAhsec() != null) {
	    dbData.setAhsec(newData.getAhsec());
	    }
	    
	    if (newData.getHslc_institute() != null) {
	    dbData.setHslc_institute(newData.getHslc_institute());
	    }
	    if (newData.getHslc_board() != null) {
	    dbData.setHslc_board(newData.getHslc_board());
	    }
	    if (newData.getHslc_subject() != null) {
	    dbData.setHslc_subject(newData.getHslc_subject());
	    }
	    if (newData.getHslc_passing_year() != null) {
	    dbData.setHslc_passing_year(newData.getHslc_passing_year());
	    }
	    if (newData.getHslc_marks_obtained() != null) {
	    dbData.setHslc_marks_obtained(newData.getHslc_marks_obtained());
	    }
	    if (newData.getHslc_max_marks() != null) {
	    dbData.setHslc_max_marks(newData.getHslc_max_marks());
	    }
	    if (newData.getHslc_percentage() != null) {
	    dbData.setHslc_percentage(newData.getHslc_percentage());
	    }
	    
	    if (newData.getHs_institute() != null) {	    
	    dbData.setHs_institute(newData.getHs_institute());
	    }
	    if (newData.getHs_board() != null) {
	    dbData.setHs_board(newData.getHs_board());
	    }
	    if (newData.getHs_subjects() != null) {
	    dbData.setHs_subjects(newData.getHs_subjects());
	    }
	    if (newData.getHs_passing_year() != null) {
	    dbData.setHs_passing_year(newData.getHs_passing_year());
	    }
	    if (newData.getHs_marks_obtained() != null) {
	    dbData.setHs_marks_obtained(newData.getHs_marks_obtained());
	    }
	    if (newData.getHs_max_marks() != null) {
	    dbData.setHs_max_marks(newData.getHs_max_marks());
	    }
	    if (newData.getHs_percentage() != null) {
	    dbData.setHs_percentage(newData.getHs_percentage());
	    }
	    
	    if (newData.getHs_subject() != null) {    
	    dbData.setHs_subject(newData.getHs_subject());
	    }
	    
	    if (newData.getJeeHolder() != null) {
	    dbData.setJeeHolder(newData.getJeeHolder());
	    }
	    if (newData.getJeeRank() != null) {
	    dbData.setJeeRank(newData.getJeeRank());
	    }
	    if (newData.getJeeScore() != null) {
	    dbData.setJeeScore(newData.getJeeScore());
	    }
	    if (newData.getJeeAppNo() != null) {
	    dbData.setJeeAppNo(newData.getJeeAppNo());
	    }
	    
	    if (newData.getCeeHolder() != null) {
	    dbData.setCeeHolder(newData.getCeeHolder());
	    }
	    if (newData.getCeeRank() != null) {
	    dbData.setCeeRank(newData.getCeeRank());
	    }
	    if (newData.getCeeScore() != null) {
	    dbData.setCeeScore(newData.getCeeScore());
	    }
	    if (newData.getCeeAppNo() != null) {
	    dbData.setCeeAppNo(newData.getCeeAppNo());
	    }
	    
	    if (newData.getDeclaration() != null) {
	    dbData.setDeclaration(newData.getDeclaration());
	    }

	    //  PHOTO UPDATE
	    try {
	    	if (photo != null && !photo.isEmpty()) {

	    	    File dir = new File(PHOTO_DIR);
	    	    if (!dir.exists()) {
	    	        dir.mkdirs();
	    	    }

	    	    String photoName = System.currentTimeMillis() + "_" + photo.getOriginalFilename();
	    	    File photoFile = new File(PHOTO_DIR + photoName);

	    	    photo.transferTo(photoFile);

	    	    dbData.setPhoto(photoName);
	    	}


	    	if (signature != null && !signature.isEmpty()) {

	    	    File dir = new File(SIGN_DIR);
	    	    if (!dir.exists()) {
	    	        dir.mkdirs();
	    	    }

	    	    String signName = System.currentTimeMillis() + "_" + signature.getOriginalFilename();
	    	    File signFile = new File(SIGN_DIR + signName);

	    	    signature.transferTo(signFile);

	    	    dbData.setSignature(signName);
	    	}


	    } catch (IOException e) {
	        throw new RuntimeException("File upload failed", e);
	    }
	//  relation set (safe)
	    dbData.setStdRegister(user);
	    
	//  FINAL SAVE → UPDATE
	    webMasterRepository.save(dbData);

	}
	    

	    
	    
}
