package com.arakkhapay.fingerprintattendances.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.arakkhapay.fingerprintattendances.model.EmployeeModel;
import com.arakkhapay.fingerprintattendances.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

// အေ classတာဝန်က Employee Loginဝင်လာတဲ့အခါ Pinကို အသုံးပြုခြင်း database ထဲက Employeeကိုရှာပီးဖို့
public class CustomUserDetailsService implements UserDetailsService {

    private final EmployeeRepository employeeRepo;

    @Override
    public UserDetails loadUserByUsername(String pin)
            throws UsernameNotFoundException {
    	// employee to search
        EmployeeModel employee = employeeRepo.findByPin(pin).orElseThrow(() ->
                        new UsernameNotFoundException("Employee not found"));

        return User.builder()
        		// employee၏ pinကို login usernameအဖြစ်သုံးေရ
                .username(employee.getPin())
                .password(employee.getPassword())
                .roles(employee.getRole())
                // Employee က activeမဟုတ်ေက loginဝင်ခွင့်မပီး
                .disabled(employee.getStatus() !=
                        com.arakkhapay.fingerprintattendances.fingerprintenum.EmployeeStatus.ACTIVE)
                .build();
    }
}