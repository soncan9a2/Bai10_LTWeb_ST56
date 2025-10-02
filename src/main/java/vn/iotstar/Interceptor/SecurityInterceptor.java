package vn.iotstar.Interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class SecurityInterceptor implements HandlerInterceptor {
    
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String uri = request.getRequestURI();
        String method = request.getMethod();
        
        response.setHeader("X-Content-Type-Options", "nosniff");
        response.setHeader("X-Frame-Options", "DENY");
        response.setHeader("X-XSS-Protection", "1; mode=block");
        response.setHeader("Strict-Transport-Security", "max-age=31536000; includeSubDomains");
        
        if (containsSuspiciousPattern(uri)) {
            response.setStatus(400);
            response.getWriter().write("Invalid request");
            return false;
        }
        
        if (isSecurityEvent(request)) {
            logSecurityEvent(request);
        }
        
        return true;
    }
    
    private boolean containsSuspiciousPattern(String uri) {
        String[] suspiciousPatterns = {
            "..", "//", "\\", "<script", "javascript:", "data:",
            "eval(", "expression(", "vbscript:", "onload=", "onerror="
        };
        
        String lowerUri = uri.toLowerCase();
        for (String pattern : suspiciousPatterns) {
            if (lowerUri.contains(pattern)) {
                return true;
            }
        }
        return false;
    }
    
    private boolean isSecurityEvent(HttpServletRequest request) {
        String userAgent = request.getHeader("User-Agent");
        String referer = request.getHeader("Referer");
        
        if (userAgent != null && (
            userAgent.toLowerCase().contains("bot") ||
            userAgent.toLowerCase().contains("crawler") ||
            userAgent.toLowerCase().contains("scanner")
        )) {
            return true;
        }
        
        if (referer != null && !referer.startsWith(request.getScheme() + "://" + request.getServerName())) {
            return true;
        }
        
        return false;
    }
    
    private void logSecurityEvent(HttpServletRequest request) {
        System.out.println("Security Event - IP: " + getClientIpAddress(request) + 
                          " - URI: " + request.getRequestURI() + 
                          " - User-Agent: " + request.getHeader("User-Agent"));
    }
    
    private String getClientIpAddress(HttpServletRequest request) {
        String xForwardedForHeader = request.getHeader("X-Forwarded-For");
        if (xForwardedForHeader == null) {
            return request.getRemoteAddr();
        } else {
            return xForwardedForHeader.split(",")[0];
        }
    }
}
