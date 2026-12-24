package mz.co.water.security;

import org.springframework.context.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig
{
	@Bean
	public PasswordEncoder passwordEncoder()
	{
		return new BCryptPasswordEncoder();
	}

	@Bean
	@Order(1)
	public SecurityFilterChain apiChain(HttpSecurity http) throws Exception
	{
		http.securityMatcher("/api/**").csrf(csrf -> csrf.disable()).sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.authorizeHttpRequests(a -> a.anyRequest().authenticated()).httpBasic(b ->
				{
				});
		return http.build();
	}

	@Bean
	@Order(2)
	public SecurityFilterChain webChain(HttpSecurity http) throws Exception
	{
		http.csrf(csrf -> csrf.disable())
				.authorizeHttpRequests(a -> a.requestMatchers("/login.xhtml", "/jakarta.faces.resource/**", "/resources/**").permitAll()
						.requestMatchers("/users.xhtml", "/users-include.xhtml", "/tariffs*.xhtml", "/settings*.xhtml").hasRole("ADMIN").anyRequest().authenticated())
				.formLogin(f -> f.loginPage("/login.xhtml").loginProcessingUrl("/login").defaultSuccessUrl("/dashboard.xhtml", true)
						.failureUrl("/login.xhtml?error=true").permitAll())
				.logout(l -> l.logoutUrl("/logout").logoutSuccessUrl("/login.xhtml?logout=true").permitAll())
				.exceptionHandling(e -> e.accessDeniedPage("/access-denied.xhtml"));
		return http.build();
	}
}