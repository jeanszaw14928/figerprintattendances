package com.arakkhapay.fingerprintattendances.service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.arakkhapay.fingerprintattendances.model.EmployeeModel;
import com.arakkhapay.fingerprintattendances.repository.EmployeeRepository;

// login ဝင်လာတဲ့ employee ၏ pinကို databaseမှာရှာပြီး password hashကို spring securityဆီပီးပို့ကောင်း
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final EmployeeRepository repo;

    public CustomUserDetailsService(EmployeeRepository repo) {
        this.repo = repo;
    }

    @Override
    public UserDetails loadUserByUsername(String pin)
            throws UsernameNotFoundException {

        EmployeeModel employee = repo.findByPin(pin)
                .orElseThrow(() ->
                    new UsernameNotFoundException("Employee PIN not found"));

        return User.withUsername(employee.getPin())
                .password("")
                .roles(employee.getRole())
                .disabled(!employee.getStatus().name().equals("ACTIVE"))
                .build();
    }
}