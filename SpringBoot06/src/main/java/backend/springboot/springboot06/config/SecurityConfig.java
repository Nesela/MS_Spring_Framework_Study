package backend.springboot.springboot06.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.password4j.BcryptPassword4jPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) {

        // csrf 비활성화 (csrf token 사용 X)
        http.csrf(csrf -> csrf.disable())
                // authorizeHttpRequests : 요청 권한 설정
                // permitAll() : 모두 허용
                // authenticated() : login 된 사용자만 허용
                .authorizeHttpRequests(auth ->
                        auth.requestMatchers("/", "/member/register", "/member/login", "/css/**", "/js/**").permitAll()
                                .requestMatchers("/board/**").authenticated()
                                .anyRequest().permitAll()
                )
                // formLogin : login 설정 (security 가 login 처리 할 수 있도록 설정)
                .formLogin(form ->
                        form.loginPage("/member/login")
                                .loginProcessingUrl("/member/login")
                                .defaultSuccessUrl("/board/list", true)
                                .failureUrl("/member/login?error=true")
                                .permitAll()
                )
                .logout(logout ->
                        logout.logoutUrl("/member/logout")
                                .logoutSuccessUrl("/"));


        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
