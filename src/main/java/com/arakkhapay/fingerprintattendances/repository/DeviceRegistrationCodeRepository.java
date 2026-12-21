package com.arakkhapay.fingerprintattendances.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.arakkhapay.fingerprintattendances.model.DeviceRegistrationCodeModel;

public interface DeviceRegistrationCodeRepository extends JpaRepository<DeviceRegistrationCodeModel, Long>{

	// Hash ဖြင့် Registration code ရှာရန်
	Optional<DeviceRegistrationCodeModel> findByCodeHash(String codeHash);
	
	// Employee တစ်ယောက် အတွက် အသုံးမပြုရသေးတဲ့ code ရှိ/မရှိ
	boolean existsByEmployee_IdAndUsedFalse(Long employeeId);
}
