package vn.iotstar.Interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {
    
    @Override
    public boolean preHandle(HttpServletRequest request, 
                           HttpServletResponse response, 
                           Object handler) throws Exception {
        
        HttpSession session = request.getSession(false);
        String uri = request.getRequestURI();
        
        if (isPublicUrl(uri)) {
            return true;
        }
        
        if (session == null || session.getAttribute("role") == null) {
            response.sendRedirect("/login");
            return false;
        }
        
        String role = (String) session.getAttribute("role");
        
        if (role.equals("ADMIN") && uri.startsWith("/admin")) {
            return true;
        }
        
        if (role.equals("USER") && uri.startsWith("/user")) {
            return true;
        }
        
        if (role.equals("ADMIN")) {
            response.sendRedirect("/admin/home");
        } else if (role.equals("USER")) {
            response.sendRedirect("/user/home");
        } else {
            response.sendRedirect("/login");
        }
        
        return false;
    }
    
    private boolean isPublicUrl(String uri) {
        return uri.equals("/") || 
               uri.equals("/login") || 
               uri.startsWith("/static/") || 
               uri.startsWith("/css/") || 
               uri.startsWith("/js/") || 
               uri.startsWith("/images/") ||
               uri.startsWith("/api/");
    }
}
