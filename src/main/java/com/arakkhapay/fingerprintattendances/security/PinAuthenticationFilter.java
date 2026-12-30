package com.arakkhapay.fingerprintattendances.security;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AbstractAuthenticationProcessingFilter;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationFailureHandler;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
// pin flow ===		login form -> pinauthenticationfilter -> pinauthenticationprovider -> employeerepository -> database pin စစ်ဆေး -မှားကေ login error -> မှန် dashboard
// အေ class က login formထဲက pinကိုဖတ်ပြီး pinauthenticationprovider ကိုပို့ပီး
public class PinAuthenticationFilter
extends AbstractAuthenticationProcessingFilter {

// (၁) Constructor
public PinAuthenticationFilter(AuthenticationManager authenticationManager) {

super(request ->
        "POST".equals(request.getMethod())
        && "/login".equals(request.getServletPath())
);

setAuthenticationManager(authenticationManager);

setSecurityContextRepository(
        new HttpSessionSecurityContextRepository()
);

setAuthenticationSuccessHandler(
        new SimpleUrlAuthenticationSuccessHandler("/login?verified")
);

setAuthenticationFailureHandler(
        new SimpleUrlAuthenticationFailureHandler("/login?error")
);
}

// (၂) attemptAuthentication Method ကို ဒီနေရာမှာ ထည့်ပါ
@Override
public Authentication attemptAuthentication(
    HttpServletRequest request,
    HttpServletResponse response) {

String pin = request.getParameter("pin");

if (pin == null || !pin.matches("[0-9]{4}")) {
    throw new BadCredentialsException("Invalid PIN");
}

PinAuthenticationToken token =
        new PinAuthenticationToken(pin);

return getAuthenticationManager().authenticate(token);
}
}
