package com.example.SaiPracticeSTS.Service;

import com.example.SaiPracticeSTS.Entity.StdRegisterEntity;

public interface StdRegisterService {
	void  registerStudent(StdRegisterEntity std);
	
	StdRegisterEntity login(String username, String password);
}