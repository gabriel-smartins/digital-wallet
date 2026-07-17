package com.github.gabrielsmartins.wallet.infrastructure.security;

import com.github.gabrielsmartins.wallet.domain.repository.UserRepository;
import com.github.gabrielsmartins.wallet.domain.valueObject.UserId;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

@Component
public class SecurityFilter extends OncePerRequestFilter {

    private final TokenService tokenService;
    private final UserRepository userRepository;

    public SecurityFilter(TokenService tokenService, UserRepository userRepository) {
        this.tokenService = tokenService;
        this.userRepository = userRepository;

    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String token = recoverToken(request);

        if (token != null) {
            String subject = tokenService.getSubject(token);

            if (subject != null) {
                var userId = new UserId(UUID.fromString(subject));

                request.setAttribute("userId", userId.id());

                var walletIdStr = tokenService.getWalletIdFromToken(token);

                if (walletIdStr != null && !walletIdStr.isBlank()) {
                    request.setAttribute("walletId", UUID.fromString(walletIdStr));
                }

                var userDomain = userRepository.findById(userId).orElse(null);

                if (userDomain != null) {
                    var userDetails = User.builder()
                            .username(userDomain.getId().id().toString())
                            .password(userDomain.getPassword())
                            .roles("USER")
                            .build();

                    var authentication = new UsernamePasswordAuthenticationToken(userDetails, null,
                            userDetails.getAuthorities()
                    );

                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            }
        }

        filterChain.doFilter(request, response);

    }


    private String recoverToken(HttpServletRequest request) {
        String authorizationHeader = request.getHeader("Authorization");
        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            return authorizationHeader.substring(7);
        }
        return null;
    }
}
