package com.example.mini_project_spring.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
public class SecurityConfig {
	
	@Bean
	  SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	    http
	      .cors(cors -> cors.configurationSource(corsConfigurationSource()))
	      .csrf(csrf -> csrf.disable())
	      .authorizeHttpRequests(auth -> auth
	        // preflight OPTIONS 허용(중요)
	    	.requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
	    	 .requestMatchers("/api/admin/auth/login", "/api/admin/auth/logout").permitAll()
	    	 .requestMatchers("/api/admin/**").hasAnyRole("ADMIN","SUPER_ADMIN")
	        .anyRequest().permitAll()
	      )
	      .formLogin(form -> form
	        .loginProcessingUrl("/api/admin/auth/login")
	        .usernameParameter("email")    
	        .passwordParameter("password")
	        .successHandler((req, res, auth) -> {
	          res.setStatus(200);
	          res.setContentType("application/json;charset=UTF-8");
	          res.getWriter().write("{\"success\":true,\"data\":null,\"message\":\"ok\"}");
	        })
	        .failureHandler((req, res, ex) -> {
	          res.setStatus(401);
	          res.setContentType("application/json;charset=UTF-8");
	          res.getWriter().write("{\"success\":false,\"data\":null,\"message\":\"login failed\"}");
	        })
	      )
	      .logout(logout -> logout
	        .logoutUrl("/api/admin/auth/logout")
	        .logoutSuccessHandler((req, res, auth) -> {
	          res.setStatus(200);
	          res.setContentType("application/json;charset=UTF-8");
	          res.getWriter().write(
	        	   "{\"success\":true,\"data\":null,\"message\":\"로그아웃 되었습니다.\"}"
	          );
	        })
	        .invalidateHttpSession(true)
	        .deleteCookies("JSESSIONID")
	      )
	    
		  .exceptionHandling(e -> e
		    	      .authenticationEntryPoint((req, res, ex) -> {
		    	        res.setStatus(401);
		    	        res.setContentType("application/json;charset=UTF-8");
		    	        res.getWriter().write(
		    	          "{\"success\":false,\"data\":null,\"message\":\"UNAUTHORIZED\"}"
		    	        );
		    	      })
		    	      .accessDeniedHandler((req, res, ex) -> {
		    	        res.setStatus(403);
		    	        res.setContentType("application/json;charset=UTF-8");
		    	        res.getWriter().write(
		    	          "{\"success\":false,\"data\":null,\"message\":\"FORBIDDEN\"}"
		    	        );
		    	      })
		   );

	    return http.build();
	  }
	
	  // ✅ CORS 정책(5173 허용 + 쿠키 허용)
	  @Bean
	  public CorsConfigurationSource corsConfigurationSource() {
	    CorsConfiguration config = new CorsConfiguration();
	    config.setAllowedOrigins(List.of(
	    		  "http://localhost:5173",
	    		  "http://127.0.0.1:5173",
	    		  "https://idol-note.vercel.app",
	    		  "https://*.vercel.app"
	    		));
	    config.setAllowedMethods(List.of("GET","POST","PUT","PATCH","DELETE","OPTIONS"));
	    config.setAllowedHeaders(List.of("*"));
	    config.setExposedHeaders(List.of("Set-Cookie"));
	    config.setAllowCredentials(true);

	    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
	    source.registerCorsConfiguration("/**", config);
	    return source;
	  }

	  @Bean
	  PasswordEncoder passwordEncoder() {
	    return new BCryptPasswordEncoder();
	  }

}
