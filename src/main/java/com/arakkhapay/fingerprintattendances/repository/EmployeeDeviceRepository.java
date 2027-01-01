package com.arakkhapay.fingerprintattendances.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.arakkhapay.fingerprintattendances.model.EmployeeDeviceModel;

public interface EmployeeDeviceRepository extends JpaRepository<EmployeeDeviceModel, Long> {

	// Device Id နဲ့ Device ကိုရှာရန်
	Optional<EmployeeDeviceModel> findByDeviceId(String deviceId);
	
	// Employee ID နဲ့ Device ကို ရှာရန်
	Optional<EmployeeDeviceModel> findByEmployee_Id(Long employeeId);
	
	// Device Id ရှိပြီးလားသား စစ်ရန်
	boolean existsByDeviceId(String deviceId);
	
	// Employee မှာ Device Register လုပ်ပြီးသားလား စစ်ရန်
	boolean existsByEmployee_Id(Long employeeId);
	
	// Active ဖြစ်တဲ့ Device ကိုသာ ရှာရန်
	Optional<EmployeeDeviceModel> findByDeviceIdAndActiveTrue(String deviceId);
	
	// Active count
	long countByActiveTrue();
	// Blocked Count
	long countByActiveFalse();
	
	// Ip Address နဲ့ Active Device ကိုရှာရန်
	Optional<EmployeeDeviceModel> findByIpAddressAndActiveTrue(String ipAddress);
	}
