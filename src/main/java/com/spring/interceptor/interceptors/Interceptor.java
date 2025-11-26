package com.spring.interceptor.interceptors;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import java.time.LocalDateTime;

@Slf4j
@Component
public class Interceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        if (handler instanceof HandlerMethod method) {

            // Check if method has @Auditable annotation
            Auditable auditable = method.getMethodAnnotation(Auditable.class);

            if (auditable != null) {

                // Audit Data Capture
                String apiPath = request.getRequestURI();
                String httpMethod = request.getMethod();
                String userAgent = request.getHeader("User-Agent");

                // If annotation has event name
                String eventName = auditable.event();

                // Create Audit Log Object (Custom POJO)

                AuditLog audit = new AuditLog();
                audit.setEvent(eventName);
                audit.setApiPath(apiPath);
                audit.setHttpMethod(httpMethod);
                audit.setUserAgent(userAgent);
                audit.setTimestamp(LocalDateTime.now());

                System.out.printf("Interceptor Audit for Event: %s\n With Data: %s\n", eventName, audit);
            }
        }

        return true;
    }
}

@Data
class AuditLog {

    private String event;
    private String apiPath;
    private String httpMethod;
    private String userAgent;
    private LocalDateTime timestamp;

    @Override
    public String toString() {
        return "AuditLog{" +
                "event='" + event + '\'' +
                ", apiPath='" + apiPath + '\'' +
                ", httpMethod='" + httpMethod + '\'' +
                ", userAgent='" + userAgent + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}