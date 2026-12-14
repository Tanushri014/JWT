package excelr.assignment._0.configuration;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import excelr.assignment._0.security.JwtAuthenticationFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {
	 @Autowired
	    private JwtAuthenticationFilter jwtAuthenticationFilter;
	 

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .sessionManagement(session ->
            session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        )

            .authorizeHttpRequests(auth -> auth
            	    .requestMatchers("/login", "/refresh").permitAll()
            	    .requestMatchers("/admin").hasAuthority("ROLE_ADMIN")
            	    .requestMatchers("/user").hasAuthority("ROLE_USER")
            	    .requestMatchers("/welcome", "/user/profile").authenticated()
            	    .anyRequest().authenticated()
            	)

            .formLogin(form -> form.disable())
            .httpBasic(basic -> basic.disable())
            
            .addFilterBefore(
                    jwtAuthenticationFilter,
                    UsernamePasswordAuthenticationFilter.class
                );


        return http.build();
    }
}