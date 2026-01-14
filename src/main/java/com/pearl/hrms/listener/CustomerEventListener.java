package com.pearl.hrms.listener;

import com.pearl.hrms.event.CustomerCreatedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class CustomerEventListener {

    @Async
    @EventListener
    public void handleCustomerCreated(CustomerCreatedEvent event) {

        // Fake delay to prove async
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("📧 Email sent to: " + event.getEmail());
        System.out.println("📱 SMS sent for customer ID: " + event.getCustomerId());
    }
}
