package com.basic.security_spboot.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.DefaultSecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

	@Bean
	public DefaultSecurityFilterChain filterChain(HttpSecurity http) {

		http.csrf(cs -> cs.disable());
		http.authorizeHttpRequests(auth -> 
									auth.requestMatchers("/api/demo/register").permitAll()
									.anyRequest().authenticated());
		http.httpBasic(Customizer.withDefaults());
		http.formLogin(Customizer.withDefaults());
		
		return http.build();
	}
	
	@Bean
	public AuthenticationManager getAuthentication(AuthenticationConfiguration authentication) {
		return authentication.getAuthenticationManager();
	}
	
	@Bean
	public InMemoryUserDetailsManager userDetailsService() {

		UserDetails admin = User.builder()
								.username("shiva")
								.password("{noop}shiva")
								.roles("ADMIN")
								.build();
		
		UserDetails user = User.builder()
								.username("ravi")
								.password("{noop}ravi")
								.roles("USER")
								.build();
		
		return new InMemoryUserDetailsManager(admin, user);
	}
	
}
