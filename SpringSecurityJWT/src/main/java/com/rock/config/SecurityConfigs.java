package com.rock.config;

import java.net.http.HttpRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.util.matcher.RequestMatcher;

import com.rock.security.JwtAuthFilter;

@Configuration
public class SecurityConfigs {

	@Autowired
	JwtAuthFilter jwtAuthFilter;
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) {
		
		return http
				.csrf(csrf->csrf.disable())
				.cors(cors->cors.disable())
				.authorizeHttpRequests(
					auth->auth
					.requestMatchers("/signup", "/login")
					.permitAll()
					//.requestMatchers("/revenue").hasRole("SUPERADMIN")
					.requestMatchers("/enrol").hasAnyRole("ADMIN", "SUPERADMIN")
					.requestMatchers("/hi").hasRole("USER")
					.anyRequest()
					.authenticated()	
				)
				.sessionManagement(session-> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.addFilterBefore(jwtAuthFilter , UsernamePasswordAuthenticationFilter.class)
		.build();

	}
	
	//sessionCreationPolicy we are telling spring that calls are stateless
	//addFilterBefore we  have to add our own filter first otherwise generally UsernamePasswordAuthenticationFilter will be executed
	
	
	//AuthenticationManager creating bean for here bcz we are using this in service layer to validate the authentication
	//if authentication success then we retrun jwt token.....
	@Bean
	AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) {
		return authenticationConfiguration.getAuthenticationManager();	
	}
	
	
	
}
