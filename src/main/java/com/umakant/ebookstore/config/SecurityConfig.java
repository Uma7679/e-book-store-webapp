package com.umakant.ebookstore.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    SecurityFilterChain configure(HttpSecurity httpSecurity, UserDetailsService userDetailsService) throws Exception {
        httpSecurity
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/static/**","/favicon.ico", "admin/sign-up").permitAll()
                        .requestMatchers("/admin/**").hasRole("Admin")
                        .requestMatchers("/**").hasAnyRole("USER", "Admin")
                        .anyRequest().authenticated()
                )
                .csrf(AbstractHttpConfigurer::disable)
                .formLogin(
                        login -> login.loginPage("/admin/login")
                                .loginProcessingUrl("/login")
                                .defaultSuccessUrl("/", true)
                                .failureForwardUrl("/admin/login?error=true")
                                .permitAll()
                )
                .userDetailsService(userDetailsService)
        ;
        return httpSecurity.build();
    }

//    @Bean
//    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder){
//        UserDetails adminUser = User.withUsername("umakant").password(passwordEncoder.encode("1234")).roles("Admin").build();
//        UserDetails normalUser = User.withUsername("uma").password(passwordEncoder.encode("123")).roles("Normal").build();
//        return new InMemoryUserDetailsManager(adminUser, normalUser);
//    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

}
