package com.arakkhapay.fingerprintattendances.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.arakkhapay.fingerprintattendances.model.DeviceRegistrationCodeModel;

public interface DeviceRegistrationCodeRepository extends JpaRepository<DeviceRegistrationCodeModel, Long>{

}
