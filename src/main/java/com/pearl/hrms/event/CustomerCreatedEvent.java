package com.pearl.hrms.event;

public class CustomerCreatedEvent {

    private Integer customerId;
    private String email;

    public CustomerCreatedEvent(Integer customerId, String email) {
        this.customerId = customerId;
        this.email = email;
    }

    public Integer getCustomerId() {
        return customerId;
    }

    public String getEmail() {
        return email;
    }
}
