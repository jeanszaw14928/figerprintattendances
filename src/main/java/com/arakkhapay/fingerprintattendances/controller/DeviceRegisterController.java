package com.arakkhapay.fingerprintattendances.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.arakkhapay.fingerprintattendances.dto.EmployeeDeviceDto;
import com.arakkhapay.fingerprintattendances.dto.RegisterUpdateDto;
import com.arakkhapay.fingerprintattendances.model.EmployeeDeviceModel;
import com.arakkhapay.fingerprintattendances.repository.EmployeeDeviceRepository;
import com.arakkhapay.fingerprintattendances.repository.EmployeeRepository;
import com.arakkhapay.fingerprintattendances.service.EmployeeDeviceService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/device")
public class DeviceRegisterController {
	// Employee Device
	private final EmployeeDeviceRepository repo;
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
		// create form
		model.addAttribute("isEdit", false);
		// Totla, Active and Blocked
		model.addAttribute("totalDevices", service.getTotalDevices());
		model.addAttribute("activeDevices", service.getActiveDevices());
		model.addAttribute("blockedDevices", service.getBlockedDevices());
		return "phoneregister/phone-register";
	}
	
	// post register
	@PostMapping("/register")
	public String registerDevice(@ModelAttribute EmployeeDeviceDto dto,
			RedirectAttributes redirectAttributes) {
		service.registerDevice(dto);
		redirectAttributes.addFlashAttribute("successMessage","Device Create Successfully");
		return "redirect:/device/register";
	}
	
	// device edit form
	@GetMapping("/edit/{id}")
	public String edit(@PathVariable Long id,Model model) {
		EmployeeDeviceModel device = repo.findById(id).orElseThrow(() -> new RuntimeException("Device not found"));
		
		RegisterUpdateDto dto = new RegisterUpdateDto();
		dto.setDeviceModel(device.getDeviceModel());
		dto.setActive(device.isActive());
		
		model.addAttribute("dto",dto);
		model.addAttribute("deviceId",id);
		// edit form
		model.addAttribute("isEdit", true);
		model.addAttribute("employees", employeerepo.findAll());
		model.addAttribute("deviceregisters",service.findAllDeviceRegister());
		model.addAttribute("deviceIpAddress",device.getIpAddress());
		model.addAttribute("deviceEmployeeName",device.getEmployee().getName());
		
		return "phoneregister/phone-register";
	}
	
	// device update
	@PostMapping("/update/{id}")
	public String updateDevice(@PathVariable Long id,
			@ModelAttribute("dto") RegisterUpdateDto dto,
			RedirectAttributes redirectAttributes) {
		service.updateDevice(id, dto);
		
		redirectAttributes.addFlashAttribute("successMessage","Device updated successfully!");
		return "redirect:/device/register";
	}
	
	// device delete
	@PostMapping("/delete/{id}")
	public String deleteDevice(@PathVariable Long id,
			RedirectAttributes redirectAttributes) {
		service.deleteDevice(id);
		redirectAttributes.addFlashAttribute("successMessage","Device deleted successfully!");
		return "redirect:/device/register";
	}
}
