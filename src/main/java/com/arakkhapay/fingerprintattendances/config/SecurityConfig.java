package com.arakkhapay.fingerprintattendances.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;

import com.arakkhapay.fingerprintattendances.security.PinAuthenticationFilter;
import com.arakkhapay.fingerprintattendances.security.PinAuthenticationProvider;
// spring security၏ login systemတစ်ခုလုံးကိုထိန်းချုပ်ပီးရေ
@Configuration
public class SecurityConfig {
	@Bean
	public AuthenticationManager authenticationManager(
			PinAuthenticationProvider provider) {
		return new ProviderManager(provider);
	}
	@Bean
	public SecurityFilterChain securityFilterChain(
	        HttpSecurity http,
	        PinAuthenticationProvider provider,
	        AuthenticationManager authenticationManager) throws Exception {

	    PinAuthenticationFilter pinFilter =
	            new PinAuthenticationFilter(authenticationManager);

	    // Session သိမ်းဖို့ Repository တစ်ခုတည်း သုံးမယ်
	    HttpSessionSecurityContextRepository contextRepository =
	            new HttpSessionSecurityContextRepository();

	    pinFilter.setSecurityContextRepository(contextRepository);

	    http
	        .securityContext(context -> context
	            .securityContextRepository(contextRepository)
	        )

	        .authenticationProvider(provider)

	        .authorizeHttpRequests(auth -> auth
	            .requestMatchers(
	                "/login",
	                "/css/**",
	                "/js/**",
	                "/images/**"
	            ).permitAll()

	            .requestMatchers("/dashboard/**")
	            .hasRole("EMPLOYEE")

	            .anyRequest().authenticated()
	        )

	        .formLogin(form -> form.disable())

	        .addFilterAt(
	            pinFilter,
	            UsernamePasswordAuthenticationFilter.class
	        )

	        .logout(logout -> logout
	            .logoutUrl("/logout")
	            .logoutSuccessUrl("/login?logout")
	            .permitAll()
	        );

	    return http.build();
	}
}
