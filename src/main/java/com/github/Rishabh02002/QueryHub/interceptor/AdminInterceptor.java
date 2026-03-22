package com.github.Rishabh02002.QueryHub.interceptor;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class AdminInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

        // 1. CRITICAL: Allow all OPTIONS requests to bypass the interceptor
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        
        String path = request.getRequestURI();
        if (path.contains("/loginAdmin") || path.contains("/registerAdmin")) {
            return true;
        }

       
        Object admin = request.getSession().getAttribute("currentAdmin");
        if (admin == null) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.getWriter().write("Access Denied: Admin session required.");
            return false;
        }
        return true;
    }
}
