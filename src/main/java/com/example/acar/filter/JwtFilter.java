package com.example.acar.filter;

import com.example.acar.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

import static java.util.Objects.isNull;

@Component
public class JwtFilter extends OncePerRequestFilter {
    // bu filter class her reqeust de okunuyor ve header varsa parse ediliyor
    // client -> filter -> parse et -> controller
    // spring burayı otomatik çalıştırır filter olduğu için ve her request kontrol edilir
    private static String BEARER_PREFIX = "Bearer ";
    private static Integer BEARER_LENGTH = 7;
    private final JwtService jwtService;

    public JwtFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        //controller öncesinde buraya düşer
        String authHeader = request.getHeader("Authorization");
        if (!isNull(authHeader) && authHeader.startsWith(BEARER_PREFIX)) {
            String token = authHeader.substring(BEARER_LENGTH);
            String username = jwtService.extractUsername(token);
            //
            UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(username,
                    null, List.of(new SimpleGrantedAuthority("ROLE_USER")));
            //SET securityContext to auth
            SecurityContextHolder.getContext().setAuthentication(auth);
        }

        filterChain.doFilter(request, response);
    }

    //Spring ayağa kalkarken:
    //SecurityConfig okunur
    //SecurityFilterChain oluşturulur
    //Senin JwtFilter bu zincire eklenir


    //Filter’lar = Servlet seviyesinde çalışır
    // Controller = Spring MVC seviyesi
}
