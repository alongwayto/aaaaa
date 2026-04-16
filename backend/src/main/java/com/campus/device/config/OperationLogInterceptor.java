package com.campus.device.config;

import com.campus.device.entity.OperationLog;
import com.campus.device.repository.OperationLogRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Component
public class OperationLogInterceptor implements HandlerInterceptor {

    private final OperationLogRepository operationLogRepository;

    public OperationLogInterceptor(OperationLogRepository operationLogRepository) {
        this.operationLogRepository = operationLogRepository;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        if ("GET".equalsIgnoreCase(request.getMethod()) || request.getRequestURI().startsWith("/api/auth")) {
            return;
        }
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth != null ? auth.getName() : "anonymous";
        OperationLog log = new OperationLog();
        log.setUsername(username);
        log.setAction(request.getMethod());
        log.setTarget(request.getRequestURI());
        log.setDetail("status=" + response.getStatus());
        operationLogRepository.save(log);
    }
}
