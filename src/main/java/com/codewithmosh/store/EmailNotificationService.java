package com.codewithmosh.store;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service("email")
@Primary
public class EmailNotificationService implements  NotificationService {
    @Value("${mail-server-settings.host}")
    private String host;

    @Value("${mail-server-settings.port}")
    private String port;
    @Override
    public void send(String message, String recipientEmail) {
        System.out.println("Recipient email: " + recipientEmail);
        System.out.println("Message: " + message);
        System.out.println("Host: " + host);
        System.out.println("Port: " + port);
    }
}
