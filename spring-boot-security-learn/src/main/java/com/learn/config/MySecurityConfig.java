package com.learn.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;

import com.learn.models.CustomUserDetail;
import com.learn.services.CustomUserDetailService;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class MySecurityConfig {
	@Autowired
	private CustomUserDetailService customUserDetailService;
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	    http
	    	.csrf().csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse())
	    	.and()
	        .authorizeHttpRequests(authorizeRequests ->
	            authorizeRequests
	            .requestMatchers("/signin").permitAll()    
	            .requestMatchers(HttpMethod.GET,"/public/**").hasRole("NORMAL")
	                .requestMatchers("/users/**").hasRole("ADMIN")
	                .anyRequest().authenticated()
	        )
	        .formLogin()
	        .loginPage("/signin")
	        .loginProcessingUrl("/dologin")
	        .defaultSuccessUrl("/users/");
	    return http.build();
	}

    @Bean
    public UserDetailsService userDetailsService() {
        PasswordEncoder encoder = passwordEncoder();
        InMemoryUserDetailsManager manager = new InMemoryUserDetailsManager();
        manager.createUser(User.withUsername("john")
            .password(encoder.encode("durgesh"))
            .roles("NORMAL")
            .build());
        manager.createUser(User.withUsername("yunus")
            .password(encoder.encode("abcd"))
            .roles("ADMIN")
            .build());
        return manager;
    }
    //role- high level overview -> Normal :READ
    //Authority - permission-> READ
    //ADMIN - READ, WRITE, UPDATE
    
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(10);
    }
    
    @Bean
    public AuthenticationManager authenticationManager(HttpSecurity http, PasswordEncoder passwordEncoder, UserDetailsService userDetailsService) 
            throws Exception {
        return http.getSharedObject(AuthenticationManagerBuilder.class)
            .userDetailsService(customUserDetailService)
            .passwordEncoder(passwordEncoder)
            .and()
            .build();
    }
 }
