package vn.iotstar.Config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.CookieLocaleResolver;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;
import vn.iotstar.Interceptor.AuthInterceptor;
import vn.iotstar.Interceptor.LoggingInterceptor;
import vn.iotstar.Interceptor.RateLimitInterceptor;
import vn.iotstar.Interceptor.SecurityInterceptor;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {
    
    @Autowired
    private AuthInterceptor authInterceptor;
    
    @Autowired
    private LoggingInterceptor loggingInterceptor;
    
    @Autowired
    private RateLimitInterceptor rateLimitInterceptor;
    
    @Autowired
    private SecurityInterceptor securityInterceptor;
    
    @Bean(name = "localeResolver")
    public LocaleResolver getLocaleResolver() {
        CookieLocaleResolver resolver = new CookieLocaleResolver();
        resolver.setCookieDomain("iotstar.vn");
        resolver.setDefaultLocale(java.util.Locale.ENGLISH);
        return resolver;
    }
    
    @Bean(name = "messageSource")
    public MessageSource getMessageResource() {
        ReloadableResourceBundleMessageSource src = new ReloadableResourceBundleMessageSource();
        src.setBasename("classpath:i18n/messages");
        src.setDefaultEncoding("UTF-8");
        return src;
    }
    
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(securityInterceptor)
                .addPathPatterns("/**");
        
        registry.addInterceptor(rateLimitInterceptor)
                .addPathPatterns("/**");
        
        registry.addInterceptor(loggingInterceptor)
                .addPathPatterns("/**");
        
        LocaleChangeInterceptor l = new LocaleChangeInterceptor();
        l.setParamName("language");
        registry.addInterceptor(l).addPathPatterns("/**");
        
        registry.addInterceptor(authInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns("/", "/login", "/static/**", "/css/**", "/js/**", "/images/**", "/api/**");
    }
}
