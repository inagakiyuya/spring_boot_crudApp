package com.example.crudapp.config;

// spring boot 3系まで
// import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
// spring boot 4系以降
import org.springframework.boot.security.autoconfigure.web.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@EnableWebSecurity
@Configuration
public class SecurityConfig {
    
    @Bean
	protected PasswordEncoder passwordEncoder() {
		//パスワードの暗号化
		return new BCryptPasswordEncoder();
	}

    @Bean
    protected SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(authz -> authz
            .requestMatchers(
                "/login",
                            "/user/signup",
                            "/webjars/**",
                            "/css/**",
                            "/js/**"
                        ).permitAll()
                        .requestMatchers(PathRequest.toH2Console()).permitAll()
                        .anyRequest().authenticated()                        
        ).formLogin(login -> login
            .loginPage("/login")
            //ログイン時のURLを指定
            .loginProcessingUrl("/login")
            //ログイン失敗時の遷移先
            .failureUrl("/login?error")
            .usernameParameter("userId")
            .passwordParameter("password")
            //認証後にリダイレクトする場所を指定
            .defaultSuccessUrl("/user/list", true)
            .permitAll()
        )
        .csrf(csrf -> csrf
            .ignoringRequestMatchers(PathRequest.toH2Console())
        )
        .headers(headers -> headers
            // Spring Security はデフォルトで X-Frame-Options: DENY を設定
            // H2 Console は画面内で frame を使うため、
            .frameOptions(frameOptions -> frameOptions.sameOrigin())
        )
        .logout(logout -> logout
            .logoutSuccessUrl("/login?logout")
            .invalidateHttpSession(true)
            .deleteCookies("JSESSIONID")
            .permitAll()
        );

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails user = User.builder()
                .username("user")
                .password(passwordEncoder().encode("password123"))
                .roles("GENERAL")
                .build();

        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder().encode("password456"))
                .roles("ADMIN")
                .build();
        
        return new InMemoryUserDetailsManager(user, admin);
    }
}
