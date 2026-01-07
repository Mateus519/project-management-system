package com.matuinidev.pm.infrastructure.notification;

import com.matuinidev.pm.application.port.out.NotificationPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class NotificationAdapter implements NotificationPort {

    private static final Logger log = LoggerFactory.getLogger(NotificationAdapter.class);

    @Override
    public void notify(String message) {
        log.info("[NOTIFY] {}", message);
    }
}
