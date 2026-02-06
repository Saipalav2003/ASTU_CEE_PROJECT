package com.example.SaiPracticeSTS.Service;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.example.SaiPracticeSTS.Entity.StdRegisterEntity;
import com.example.SaiPracticeSTS.Repository.StdRegisterRepository;

@Service
public class StdRegisterServiceImpl implements StdRegisterService {
	
	@Autowired
	private StdRegisterRepository repo;
	
	@Override
	public void registerStudent(StdRegisterEntity std) {
		 if (repo.existsByMobile(std.getMobile())) {
		        throw new RuntimeException("Mobile already registered");
		    }

		    if (repo.existsByEmail(std.getEmail())) {
		        throw new RuntimeException("Email already registered");
		    }
		
		    // 🔥 APPLICATION NUMBER GENERATION
		    Long startNo = 261000001L;

		    Long nextAppNo = repo.findTopByOrderByApplicationNoDesc()
		            .map(last -> last.getApplicationNo() + 1)
		            .orElse(startNo);

		    std.setApplicationNo(nextAppNo);   // ⭐ MOST IMPORTANT LINE

		    repo.save(std);
		    
		    // 🔹 OTP generate
		    String otp = String.valueOf(100000 + new Random().nextInt(900000));
		    std.setOtp(otp);

		 // 4️⃣ Registration date (VERY IMPORTANT)
		    std.setRegistrationDate(LocalDateTime.now());
		    
		    repo.save(std);

		    System.out.println("Register OTP for " + std.getMobile() + " = " + otp);
		    
	}

	
	@Override
	public StdRegisterEntity login(String username, String password) {

		Long applicationNo = null;

	    try {
	        applicationNo = Long.parseLong(username);
	    } catch (Exception e) {
	        // not a number → email or mobile
	    }
		
	    return repo
	        .findByEmailOrMobileOrApplicationNoAndPassword(
	            username,  // email
	            username,  // mobile
	            applicationNo,
	            password
	        )
	        .orElse(null);
	}
	
	

}
