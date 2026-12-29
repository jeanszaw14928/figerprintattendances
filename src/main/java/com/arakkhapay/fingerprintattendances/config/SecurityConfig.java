package com.arakkhapay.fingerprintattendances.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.arakkhapay.fingerprintattendances.service.CustomUserDetailsService;

// spring security၏ login systemတစ်ခုလုံးကိုထိန်းချုပ်ပီးရေ
@Configuration
public class SecurityConfig {
	private final CustomUserDetailsService userDetailsService;
	private final PasswordEncoder passwordEncoder;
	
	public SecurityConfig(
			CustomUserDetailsService userDetailsService,
			PasswordEncoder passwordEncoder) {
		this.userDetailsService = userDetailsService;
		this.passwordEncoder = passwordEncoder;
	}
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http)throws Exception{
		http
			.userDetailsService(userDetailsService)
			.authorizeHttpRequests(auth -> auth
					.requestMatchers("/login","/css/**","/js/**","/images/**").permitAll()
					.requestMatchers("/dashboard/**")
					.hasRole("EMPLOYEE") // employee role ကိုစစ်တယ်
					.anyRequest().authenticated()
					)
			.formLogin(form -> form
					.loginPage("/login") // login page သတ်မှတ်
					.loginProcessingUrl("/login")
					.usernameParameter("pin") // pinကို usernameအဖြစ်သုံး
					.passwordParameter("password") // password ကိုစစ်
					.defaultSuccessUrl("/dashboard", true) // login အောင်မြင်ကေ dashboardကိုလား
					.failureUrl("/login?error") // မအောင်မြင်ကေ error ပြ
					.permitAll()
					)
			.logout(logout -> logout
					.logoutUrl("/logout")
					.logoutSuccessUrl("/login?logout")
					.permitAll()
					);
		return http.build();
	}
	
}
