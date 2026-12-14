package com.rock.springConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SpringConfigurationClass {
	
	@Bean
	public PasswordEncoder getPasswordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public UserDetailsService userDetailsServiceGet(PasswordEncoder passwordEncoder) {
		
		String pwd1= passwordEncoder.encode("Thelidhu");
		
		String pwd2 = passwordEncoder.encode("Cheptharu");
		
		System.out.println(pwd1);
		System.out.println(pwd2);
		
		UserDetails userDetails1 = User.builder()
									.username("Rakesh")
									.password(pwd1)
									.build();
		
		UserDetails userDetails2 = User.builder()
												.username("Veer")
												.password(pwd2)
												.build();
		
		return new InMemoryUserDetailsManager(userDetails1, userDetails2);
		
	}
	
	@Bean
	public SecurityFilterChain httpSecurityFilterChain(HttpSecurity httpSecurity) {
		
		return httpSecurity.authorizeHttpRequests(
											auth->auth.requestMatchers("/hi", "/bye")
														.authenticated()
														.requestMatchers("/open")
														.permitAll()
														.requestMatchers("/noAccess")
														.denyAll()
											)
											.formLogin(Customizer.withDefaults())
											.httpBasic(Customizer.withDefaults())
											.build();
		
	}

}
