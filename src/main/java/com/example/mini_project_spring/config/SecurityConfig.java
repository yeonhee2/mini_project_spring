package com.example.mini_project_spring.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	
	@Bean
	  SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	    http
	      .csrf(csrf -> csrf.disable())
	      .authorizeHttpRequests(auth -> auth
	        .requestMatchers("/admin/auth/login", "/admin/auth/logout").permitAll()
	        .requestMatchers("/admin/**")
	        .hasAnyRole("ADMIN","SUPER_ADMIN")
	        .anyRequest().permitAll()
	      )
	      .formLogin(form -> form
	        .loginProcessingUrl("/admin/auth/login")
	        .successHandler((req, res, auth) -> {
	          res.setStatus(200);
	          res.setContentType("application/json;charset=UTF-8");
	          res.getWriter().write("{\"ok\":true}");
	        })
	        .failureHandler((req, res, ex) -> {
	          res.setStatus(401);
	          res.setContentType("application/json;charset=UTF-8");
	          res.getWriter().write("{\"ok\":false}");
	        })
	      )
	      .logout(logout -> logout
	        .logoutUrl("/admin/auth/logout")
	        .logoutSuccessHandler((req, res, auth) -> {
	          res.setStatus(200);
	          res.setContentType("application/json;charset=UTF-8");
	          res.getWriter().write("{\"ok\":true}");
	        })
	        .invalidateHttpSession(true)
	        .deleteCookies("JSESSIONID")
	      );

	    return http.build();
	  }

	  @Bean
	  PasswordEncoder passwordEncoder() {
	    return new BCryptPasswordEncoder();
	  }

}
