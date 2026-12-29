package com.arakkhapay.fingerprintattendances.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.arakkhapay.fingerprintattendances.dto.EmployeeDto;
import com.arakkhapay.fingerprintattendances.model.EmployeeModel;
import com.arakkhapay.fingerprintattendances.model.WorkModel;
import com.arakkhapay.fingerprintattendances.repository.EmployeeRepository;
import com.arakkhapay.fingerprintattendances.repository.WorkRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeService {

	// employee repo
	private final EmployeeRepository employeeRepo;
	// work repo
	private final WorkRepository workRepo;
	
	// Employee create
	public EmployeeModel create(EmployeeDto dto) {
		if(employeeRepo.existsByPin(dto.getPin())) {
			throw new IllegalArgumentException("PIN already exists!");  
		}
		
		WorkModel work = workRepo.findById(dto.getWorkId()).orElseThrow(() -> new RuntimeException("Work not foung"));
		
		EmployeeModel employee = new EmployeeModel();
		
		employee.setPin(dto.getPin());
		employee.setName(dto.getName());
		employee.setWork(work);
		employee.setStatus(dto.getStatus());
		
		return employeeRepo.save(employee); 	
	}
	
	// Employee List
	public List<EmployeeModel>employeeList(){
		return employeeRepo.findAll();
	}
	
	// Find Employee By Id
	public EmployeeModel findById(Long id) {
		return employeeRepo.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
	}
	
	// Employee update
	public EmployeeModel update(EmployeeDto dto) {
		EmployeeModel employee = findById(dto.getId());
		
		Optional<EmployeeModel> existing = employeeRepo.findByPin(dto.getPin());
		
		if(existing != null && !existing.get().equals(employee.getId())) {
			throw new IllegalArgumentException("PIN already exists!");
		}
		
		WorkModel work = workRepo.findById(dto.getWorkId()).orElseThrow(() -> new RuntimeException("Work not found!"));
		
		employee.setPin(dto.getPin());
		employee.setName(dto.getName());
		employee.setWork(work);
		employee.setStatus(dto.getStatus());
		
		return employeeRepo.save(employee);
	}
	
	// Employee Delete
	public void delete(Long id) {
		EmployeeModel employee = findById(id);
		employeeRepo.delete(employee);
	}
	
	// worklist
	public List<WorkModel> worklist(){
		return workRepo.findAll();
	}
}
