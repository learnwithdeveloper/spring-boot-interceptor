package com.spring.interceptor.interceptors;

import com.spring.interceptor.models.AuthRole;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import java.util.Objects;

@Slf4j
@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        log.info("Pre Handle Execution API Path : {}", request.getRequestURI());

        if (handler instanceof HandlerMethod method) {
            AuthRole authRole = method.getMethodAnnotation(AuthRole.class);
            if (Objects.nonNull(authRole)) {
                String[] roles = authRole.roles();
                String description = authRole.description();
                log.info("Pre Handle Auth Validation For Role : {} And Description : {}", roles, description);
                response.setStatus(HttpStatus.FORBIDDEN.value());
                response.getWriter().write("Role Required");
                return false;
            }
        }
        return HandlerInterceptor.super.preHandle(request, response, handler);
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        log.info("Post Handle Execution");
        HandlerInterceptor.super.postHandle(request, response, handler, modelAndView);
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        log.info("After Completion Execution");
        HandlerInterceptor.super.afterCompletion(request, response, handler, ex);
    }
}
