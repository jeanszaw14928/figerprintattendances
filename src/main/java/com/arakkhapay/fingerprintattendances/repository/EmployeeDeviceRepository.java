package com.arakkhapay.fingerprintattendances.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.arakkhapay.fingerprintattendances.model.EmployeeDeviceModel;

public interface EmployeeDeviceRepository extends JpaRepository<EmployeeDeviceModel, Long> {

}
