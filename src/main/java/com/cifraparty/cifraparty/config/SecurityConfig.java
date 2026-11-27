package com.cifraparty.cifraparty.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Desativa CSRF para facilitar testes via API REST
            .authorizeHttpRequests(auth -> auth
                // Permite acesso público para listar músicas e cifras (leitura)
                .requestMatchers(HttpMethod.GET, "/cifras/**", "/musicas/**", "/generos**", "/artistas**").permitAll()
                
                // Exemplo: Protege a rota de alterar status exigindo papel de ADMIN
                .requestMatchers(HttpMethod.PATCH, "/cifras/*/status").hasRole("ADMIN")
                
                // Qualquer outra requisição precisa estar autenticada
                .anyRequest().authenticated()
            )
            .httpBasic(Customizer.withDefaults()); // Usa autenticação HTTP Basic (usuário e senha)

        return http.build();
    }
}