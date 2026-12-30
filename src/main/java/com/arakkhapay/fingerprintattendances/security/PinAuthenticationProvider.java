package com.arakkhapay.fingerprintattendances.security;

import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;

import org.springframework.stereotype.Component;

import com.arakkhapay.fingerprintattendances.model.EmployeeModel;
import com.arakkhapay.fingerprintattendances.repository.EmployeeRepository;
// အေ class တာဝန်က ဝန်ထမ်း ထည့်လိုက်တဲ့ pin ကိုရယူမယ်။
// databaseထဲမှာ pinရှိ/မရှိ စစ်မယ်
// မှန်ကန်ရင် role employee ပေးမယ်
// မမှန်ရင် loginပယ်ချ
@Component
public class PinAuthenticationProvider implements AuthenticationProvider {

    private final EmployeeRepository repo;

    public PinAuthenticationProvider(EmployeeRepository repo) {
        this.repo = repo;
    }

    @Override
    public Authentication authenticate(Authentication authentication) {

        String pin = authentication.getName();

        EmployeeModel employee = repo.findByPin(pin)
                .orElseThrow(() ->
                    new BadCredentialsException("Invalid PIN"));

        if (employee.getStatus() == null ||
                !employee.getStatus().name().equals("ACTIVE")) {
            throw new BadCredentialsException("Employee is inactive");
        }

        return new PinAuthenticationToken(
                employee.getPin(),
                java.util.List.of(
                    new org.springframework.security.core.authority.SimpleGrantedAuthority(
                        "ROLE_" + employee.getRole()
                    )
                )
        );
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return PinAuthenticationToken.class.isAssignableFrom(authentication);
    }
}