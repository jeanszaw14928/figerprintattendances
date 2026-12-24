package com.arakkhapay.fingerprintattendances.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.arakkhapay.fingerprintattendances.dto.EmployeeDeviceDto;
import com.arakkhapay.fingerprintattendances.repository.EmployeeRepository;
import com.arakkhapay.fingerprintattendances.service.EmployeeDeviceService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/device")
public class DeviceRegisterController {
	private final EmployeeDeviceService service;
	//employee
	private final EmployeeRepository employeerepo;

	// register
	@GetMapping("/register")
	public String  Device(Model model) {
		model.addAttribute("dto", new EmployeeDeviceDto());
		model.addAttribute("employees", employeerepo.findAll());
		// phone device list
		model.addAttribute("deviceregisters",service.findAllDeviceRegister());
		return "phone-register";
	}
	
	// post register
	@PostMapping("/register")
	public String registerDevice(@ModelAttribute EmployeeDeviceDto dto) {
		service.registerDevice(dto);
		return "redirect:/device/register";
	}
}
