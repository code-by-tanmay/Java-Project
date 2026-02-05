package com.toc.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.access.hierarchicalroles.RoleHierarchy;
import org.springframework.security.access.hierarchicalroles.RoleHierarchyImpl;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.toc.Services.UserDetail;

import static org.springframework.security.config.Customizer.withDefaults;


@Configuration
@EnableWebSecurity
@EnableAutoConfiguration
public class SecurityConfig {

	@Autowired
	private UserDetail userdetail;

	@Bean
	public SecurityFilterChain securityfilter(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(requests -> requests
                                .requestMatchers("/user/register","/user/login").permitAll()
                                .requestMatchers("/api/user/**").hasRole("user")
                                .requestMatchers("/api/admin/**").hasRole("admin")
                                .requestMatchers("/api/administrator").hasRole("administrator")
                                .anyRequest().authenticated()
                )
                .httpBasic(withDefaults());
        
		return http.build();
	}
	
	@Bean
	public PasswordEncoder passwordencoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public AuthenticationManager authenticatinmanager(HttpSecurity http,PasswordEncoder encoder) throws Exception {
		return http.getSharedObject(AuthenticationManagerBuilder.class)
				.userDetailsService(userdetail)
				.passwordEncoder(encoder)
				.and()
				.build();
	}
	
	 @Bean
	    public RoleHierarchy roleHierarchy() {
	        RoleHierarchyImpl hierarchy = new RoleHierarchyImpl();
	        hierarchy.setHierarchy("ROLE_ADMINISTRATOR > ROLE_ADMIN \n ROLE_ADMIN > ROLE_USER");
	        return hierarchy;
	    }
	
}
