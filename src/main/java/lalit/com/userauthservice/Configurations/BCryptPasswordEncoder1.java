package lalit.com.userauthservice.Configurations;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.MacAlgorithm;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import javax.crypto.SecretKey;


@Configuration
public class BCryptPasswordEncoder1 {
    
    @Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder(){
     return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain configure(HttpSecurity http) throws Exception {
        http.cors().disable();
        http.csrf().disable();
        http.authorizeHttpRequests(au ->au.anyRequest().permitAll() );
        return http.build();

    }

    @Bean
    public SecretKey secretKey(){
            MacAlgorithm algorithm = Jwts.SIG.HS256;
        SecretKey secretKey =algorithm.key().build();
        return secretKey;
    }
}
