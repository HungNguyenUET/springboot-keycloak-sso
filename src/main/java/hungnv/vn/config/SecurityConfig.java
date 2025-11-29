package hungnv.vn.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    @SuppressWarnings("removal")
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/public/**", "/css/**", "/js/**").permitAll()
                        .anyRequest().authenticated()
                )
                .oauth2Login(oauth2 -> oauth2
                         .defaultSuccessUrl("/welcome") // tuỳ chọn
                )
                .oauth2Client() // nếu app cần gọi downstream APIs using Oauth2AuthorizedClient
                .and()
                .oauth2ResourceServer(rs -> rs
                        .jwt()
                )
                .csrf(csrf -> csrf.ignoringRequestMatchers("/api/**")); // tuỳ chỉnh cho API
        return http.build();
    }

}
