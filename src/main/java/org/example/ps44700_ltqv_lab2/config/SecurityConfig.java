package org.example.ps44700_ltqv_lab2.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

//    @Bean
//    public PasswordEncoder passwordEncoder(){
//        return new BCryptPasswordEncoder();
//    }

    // ĐÃ XÓA @Bean userDetailsService ở đây vì DaoUserDetailsManager đã có @Service rồi (Giúp fix lỗi 2 beans)

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests(auth -> auth

                        // /poly/url1: Authenticated (Chỉ cần đăng nhập)
                        .requestMatchers("/poly/url1").authenticated()

                        // /poly/url2: Chỉ dành cho USER
                        .requestMatchers("/poly/url2").hasRole("USER")

                        // /poly/url3: Chỉ dành cho ADMIN
                        .requestMatchers("/poly/url3").hasRole("ADMIN")

                        // /poly/url4: Dành cho cả USER và ADMIN
                        .requestMatchers("/poly/url4").hasAnyRole("USER", "ADMIN")

                        // Các URL còn lại: PermitAll (Cho phép tất cả)
                        .anyRequest().permitAll()
                )

                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/", true)
                        .permitAll()
                )

                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/")
                );

        return http.build();
    }
}