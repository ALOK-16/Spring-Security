package com.example.config;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;

import java.io.IOException;
//we impplement authenticationentry point to send response when someone try to access end point
// and is unauthenticated we use this instrad of httpbasic
// so that we have full control over it so we can send our custom response
public class CustomEntryPoint implements AuthenticationEntryPoint {
    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException authException) throws IOException {

        //www-authenticate tell brower to pop up login page basic mean basic type of login realm means secured area
        response.addHeader("WWW-Authenticate", "Basic realm=\"OTHER\"");
        // ✅ Set status FIRST
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

        // ✅ Set content type
        response.setContentType("text/plain");

        // ✅ Add header
        response.addHeader("message", "Luke i am your father");

        // ✅ Write body
        response.getWriter().write("Unauthorized! Luke i am your father");

        // ✅ VERY IMPORTANT (force write)
        response.getWriter().flush();
    }
}
