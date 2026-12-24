package antifraud.config;

import jakarta.servlet.DispatcherType;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import static antifraud.config.Role.*;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final RestAuthenticationEntryPoint restAuthenticationEntryPoint;

    @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .httpBasic(Customizer.withDefaults())
                .csrf(CsrfConfigurer::disable)
                .exceptionHandling(handing -> handing
                        .authenticationEntryPoint(restAuthenticationEntryPoint)
                )
                .headers(headers -> headers.frameOptions(HeadersConfigurer.FrameOptionsConfig::disable))
                .authorizeHttpRequests(requests -> requests
                        .requestMatchers(HttpMethod.POST, "/api/auth/user").permitAll()
                        .requestMatchers(HttpMethod.DELETE,"/api/auth/user/{username}").hasRole(ADMINISTRATOR.name())
                        .requestMatchers(HttpMethod.GET,"/api/auth/list").hasAnyRole(ADMINISTRATOR.name(), SUPPORT.name())
                        .requestMatchers(HttpMethod.POST,"/api/antifraud/transaction").hasRole(MERCHANT.name())
                        .requestMatchers(HttpMethod.PUT, "/api/antifraud/transaction").hasRole(SUPPORT.name())
                        .requestMatchers(HttpMethod.GET, "/api/antifraud/history/**").hasRole(SUPPORT.name())
                        .requestMatchers(HttpMethod.PUT, "/api/auth/access", "/api/auth/role").hasRole(ADMINISTRATOR.name())
                        .requestMatchers("/api/antifraud/suspicious-ip/**", "/api/antifraud/stolencard/**").hasRole(SUPPORT.name())
                        .requestMatchers("/actuator/shutdown" ).permitAll()

                        .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()

                        .anyRequest().denyAll()
                )
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS) // no session
                )
                .build();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder(12);
    }


}
