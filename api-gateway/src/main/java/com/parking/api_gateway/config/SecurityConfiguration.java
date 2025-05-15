package com.parking.api_gateway.config;

import jakarta.ws.rs.HttpMethod;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractAuthenticationFilterConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{
        /*
        return httpSecurity
                .csrf().disable()
                .authorizeHttpRequests(registry->{
                    registry.requestMatchers("/api/v1/auth/**").permitAll();
                    registry.requestMatchers("/error").permitAll();
                    registry.requestMatchers("/api/v1/vehicles/**").hasRole("ADMIN");
                    registry.requestMatchers(HttpMethod.GET, "/api/v1/parking-spots/**").hasRole("USER");
                    registry.requestMatchers("/api/v1/parking-spots/**").hasRole("ADMIN");
                    registry.anyRequest().authenticated();
                })
                .httpBasic().disable()
                .anonymous()// cambiar cuando ponga JWT
                .and()
                .build();


         */

        return httpSecurity
                .csrf().disable()
                .authorizeHttpRequests()
                .anyRequest().permitAll()
                .and()
                .build();
    }


}
