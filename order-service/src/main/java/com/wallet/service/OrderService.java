package com.wallet.service;

import com.wallet.client.UserClient;
import com.wallet.dto.User;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    @Autowired
    UserClient userClient;

    @CircuitBreaker(name = "userService", fallbackMethod = "fallback")
    @Retry(name = "userService")
    public String placeOrder(Long userId) {
        User user = userClient.getUser(userId);
        return "Order placed for user: " + user.getUsername();
    }
    public String fallback(Long userId, Exception e) {
        return "Fallback: User service is down";
    }
}
