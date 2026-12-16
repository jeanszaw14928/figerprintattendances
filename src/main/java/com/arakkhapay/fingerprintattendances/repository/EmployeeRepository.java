package com.arakkhapay.fingerprintattendances.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.arakkhapay.fingerprintattendances.model.EmployeeModel;

public interface EmployeeRepository extends JpaRepository<EmployeeModel, Long>{

	// PIn ရှိပြီးသားလား စစ်ရန် 
	boolean existsByPin(String pin);
	
	// PIN ဖြင့် Employee ရှာရန်
	EmployeeModel findByPin(String pin);
}
