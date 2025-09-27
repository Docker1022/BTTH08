//package ute.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//@EnableWebSecurity
//public class SecurityConfig {
//
//    @Bean
//    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//        http
//            .authorizeHttpRequests(auth -> auth
//                // MỞ QUYỀN cho Swagger/OpenAPI
//                .requestMatchers(
//                    "/v3/api-docs/**",
//                    "/swagger-ui/**",
//                    "/swagger-ui.html"
//                ).permitAll()
//
//                // (tuỳ bạn) mở quyền trang MVC public
//                .requestMatchers("/", "/admin/**", "/css/**", "/js/**", "/images/**").permitAll()
//
//                // các request khác yêu cầu đăng nhập
//                .anyRequest().authenticated()
//            )
//            // demo thì tắt CSRF cho dễ test API; sản phẩm thực cân nhắc bật lại
//            .csrf(csrf -> csrf.disable());
//
//        return http.build();
//    }
//}
