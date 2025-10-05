package com.tp.service.serviceImpl;

import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Optional;
@Component("auditAwareImpl")
public class AuditAwareImpl implements AuditorAware<String> {

    @Override
    public Optional<String> getCurrentAuditor() {
        if (SecurityContextHolder.getContext() == null
                || SecurityContextHolder.getContext().getAuthentication() == null
                || !SecurityContextHolder.getContext().getAuthentication().isAuthenticated()) {
            return Optional.of("SYSTEM"); // default for unauthenticated cases
        }

        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        System.out.println("from audit --> " + username);
        return Optional.ofNullable(username);
    }

}
