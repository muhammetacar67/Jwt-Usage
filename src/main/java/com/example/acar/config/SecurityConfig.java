package com.example.acar.config;

import com.example.acar.filter.JwtFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity // Optional in Boot, but provides clarity
public class SecurityConfig {
    private final JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable()) //Cross-Site Request Forgery (CSRF) protection
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/public").permitAll() // public url için herkese açık
                        .requestMatchers("/user").hasRole("USER") // user url için ise User ROLE sahip olanlar için açık
                        .requestMatchers("/admin").hasRole("ADMIN") // admin url için ise admin url e ait olanlar açık
                        .requestMatchers("/auth/**").permitAll()   // ** jwt için yapılan endpoint -> burası için login aşamasında olduğu için her isteği kabul etmek zorunda
                        .anyRequest().authenticated()  // geri kalan tüm endpointler için ise login olanlar girebilecek
                )
                .httpBasic(Customizer.withDefaults())
                .build();
    }

    @Bean
    // bu bean Yani Spring startup olurken bunu alır ve kendi authentication sistemine koyar.
    public UserDetailsService users() {
        UserDetails user = User
                .withUsername("user")
                .password("{noop}1234")
                .roles("USER")
                .build();

        UserDetails admin = User
                .withUsername("admin")
                .password("{noop}1234")
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(user, admin);

        // InMemoryUserDetailsManager kullanıcıları ram de yöneteceğiz çünkü şidilik db veya api call yapmayacağız
        // UserDetails ile 2 tane admin ve user rolune sahip kullanıcı oluşturduk tabiki ram içinde tutuyoruz uygulama restart olduğunda tekrardan oluşmalı
        //{noop} kullanımı ise aslıdna spring securiy bunu hashliyor ama biz burada {noop} ile şifreleme yapma diyoruz
    }

}
