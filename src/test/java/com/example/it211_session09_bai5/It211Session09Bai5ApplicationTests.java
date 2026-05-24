package com.example.it211_session09_bai5;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class It211Session09Bai5ApplicationTests {

    @Autowired
    private OrderService orderService;

    @Test
    void contextLoads() {
    }

    @Test
    void testOrderServiceLogging() {
        assertThrows(RuntimeException.class, () -> {
            orderService.createOrder();
        });
    }

}
