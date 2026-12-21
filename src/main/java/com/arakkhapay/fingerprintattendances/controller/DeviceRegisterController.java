package com.arakkhapay.fingerprintattendances.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/device")
public class DeviceRegisterController {

	// register
	@GetMapping("/register")
	public String  Device() {
		return "phone-register";
	}
}
