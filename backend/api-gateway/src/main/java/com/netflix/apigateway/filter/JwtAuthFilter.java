package com.netflix.apigateway.filter;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.annotation.Order;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import com.netflix.apigateway.util.JwtUtil;

import org.springframework.http.HttpHeaders;
import reactor.core.publisher.Mono;

@Order(-1)
@Component
public class JwtAuthFilter implements GlobalFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

    	String authHeader = exchange.getRequest()
    	        .getHeaders()
    	        .getFirst("Authorization");

    	if (authHeader == null) {
    	    authHeader = exchange.getRequest()
    	            .getHeaders()
    	            .getFirst("authorization");
    	}
    	System.out.println("ALL HEADERS: " + exchange.getRequest().getHeaders());
     

        if (authHeader != null && authHeader.startsWith("Bearer ")) {

            String token = authHeader.substring(7);

            try {
                jwtUtil.validateToken(token);

                String username = jwtUtil.extractUsername(token);
                String role = jwtUtil.extractRole(token);

                System.out.println("User: " + username);
                System.out.println("Role: " + role);

                List<SimpleGrantedAuthority> authorities =
                        List.of(new SimpleGrantedAuthority(role));

                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                username,
                                null,
                                authorities
                        );

                return chain.filter(exchange)
                        .contextWrite(context -> 
                        context.put(org.springframework.security.core.context.SecurityContext.class,
                            new org.springframework.security.core.context.SecurityContextImpl(authentication)
                        )
                    );

            } catch (Exception e) {
                System.out.println("JWT ERROR: " + e.getMessage());
                return chain.filter(exchange);
            }
        }

        return chain.filter(exchange);
    }
}