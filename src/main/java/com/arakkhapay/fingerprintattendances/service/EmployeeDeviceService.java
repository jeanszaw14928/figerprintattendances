package com.arakkhapay.fingerprintattendances.service;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.arakkhapay.fingerprintattendances.dto.EmployeeDeviceDto;
import com.arakkhapay.fingerprintattendances.fingerprintenum.DeviceEnum;
import com.arakkhapay.fingerprintattendances.model.EmployeeDeviceModel;
import com.arakkhapay.fingerprintattendances.model.EmployeeModel;
import com.arakkhapay.fingerprintattendances.repository.EmployeeDeviceRepository;
import com.arakkhapay.fingerprintattendances.repository.EmployeeRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeDeviceService {
	// EmployeeDeviceRepo
	private final EmployeeDeviceRepository employeedevicerepo;
	// Employee
	private final EmployeeRepository employeerepo;
	
	// Device Register
	@Transactional
	public EmployeeDeviceModel registerDevice(EmployeeDeviceDto dto) {
		// Dto ကနေ employee ကိုယူပြီး database ကိုရှာမယ်
		EmployeeModel employee = employeerepo.findById(dto.getEmployeeId())
				.orElseThrow(() -> new RuntimeException("Employee not found"));
		
		// Employee မှာ Device Register လုပ်ပြီးသားလား စစ်ဖို့
		if(employeedevicerepo.existsByEmployee_Id(dto.getEmployeeId())) {
			throw new RuntimeException("Employee already has a registered device");
		}
		//uuid က device တစ်လုံးချင်းစီကို ခွဲခြားသတ်မှတ် unique id
		String deviceId = UUID.randomUUID().toString();
		// new Model object
		EmployeeDeviceModel device = new EmployeeDeviceModel();
		device.setEmployee(employee);
		device.setDeviceId(deviceId);
		device.setIpAddress(dto.getIpAddress());
		device.setDeviceModel(dto.getDeviceModel());
		device.setActive(dto.getActive() == DeviceEnum.ACTIVE);
		return employeedevicerepo.save(device);
	}
}
