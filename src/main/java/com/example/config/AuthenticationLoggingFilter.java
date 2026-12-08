package com.example.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.springframework.stereotype.Component;

import java.io.IOException;
@Component
public class AuthenticationLoggingFilter implements Filter {

    private static final Logger logger =
            LogManager.getLogger(AuthenticationLoggingFilter.class);

    @Override
    public void doFilter(ServletRequest servletRequest,
                         ServletResponse servletResponse,
                         FilterChain filterChain)
            throws IOException, ServletException {

        var httpRequest = (HttpServletRequest) servletRequest;
        var httpResponse = (HttpServletResponse) servletResponse;

        var requestId = httpRequest.getHeader("Request-Id");

        logger.info("Successfully authenticated request with ID: {}", requestId);

        filterChain.doFilter(servletRequest, servletResponse);
    }
}