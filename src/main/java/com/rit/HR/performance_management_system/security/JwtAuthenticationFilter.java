//package com.rit.HR.performance_management_system.security;
//
//import java.io.IOException;
//
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//@Component
//public class JwtAuthenticationFilter  extends OncePerRequestFilter{
//	
//	JwtUtil jwtUtil;
//	CustomUserDetailsService customUserDetailsService;
//	public JwtAuthenticationFilter(JwtUtil jwtUtil, CustomUserDetailsService customUserDetailsService) {
//		this.jwtUtil = jwtUtil;
//		this.customUserDetailsService = customUserDetailsService;
//	}
//	
//	
//	@Override
//	protected void doFilterInternal(HttpServletRequest request,HttpServletResponse response,FilterChain filterChain)
//	
//	throws ServletException,IOException{
//		
//		try {
//		final String header = request.getHeader("Authorization");
//		
//		String username = null;
//		String token = null;
//		
//		if ( header != null && header.startsWith("Bearer ")) {
//			
//			token = header.substring(7);
//			username = jwtUtil.extractUsername(token);
//		}
//		
//		if (username !=null && SecurityContextHolder.getContext().getAuthentication() ==null)
//		{
//			UserDetails userDetails=customUserDetailsService.loadUserByUsername(username);
//			
//			if (jwtUtil.validateToken(token, username)) {
//				
//				UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
//				
//				SecurityContextHolder.getContext().setAuthentication(authToken);
//			}
//		}
//		
//		filterChain.doFilter(request, response);
//
//
//} catch (Exception e) {
//
//    e.printStackTrace();
//
//    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//    response.getWriter().write("Invalid or expired token");
//
//}
//	}}

package com.rit.HR.performance_management_system.security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    JwtUtil jwtUtil;
    CustomUserDetailsService customUserDetailsService;

    public JwtAuthenticationFilter(JwtUtil jwtUtil,
                                   CustomUserDetailsService customUserDetailsService) {
        this.jwtUtil = jwtUtil;
        this.customUserDetailsService = customUserDetailsService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        try {

            // DEBUG: Check which API is being called
            System.out.println("REQUEST URI: " + request.getRequestURI());

            final String header = request.getHeader("Authorization");

            String username = null;
            String token = null;

            if (header != null && header.startsWith("Bearer ")) {

                token = header.substring(7);

                // DEBUG
                System.out.println("TOKEN FOUND");

                username = jwtUtil.extractUsername(token);

                // DEBUG
                System.out.println("USERNAME FROM TOKEN: " + username);
            }

            if (username != null &&
                    SecurityContextHolder.getContext().getAuthentication() == null) {

                UserDetails userDetails =
                        customUserDetailsService.loadUserByUsername(username);

                // DEBUG
                System.out.println("AUTHORITIES: " + userDetails.getAuthorities());

                if (jwtUtil.validateToken(token, username)) {

                    UsernamePasswordAuthenticationToken authToken =
                            new UsernamePasswordAuthenticationToken(
                                    userDetails,
                                    null,
                                    userDetails.getAuthorities()
                            );

                    SecurityContextHolder.getContext()
                            .setAuthentication(authToken);

                    // DEBUG
                    System.out.println("TOKEN VALIDATION SUCCESS");
                }
            }

            // Continue request
            filterChain.doFilter(request, response);

        } catch (Exception e) {

            e.printStackTrace();

            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

            response.getWriter().write("JWT ERROR: " + e.getMessage());
        }
    }
}
