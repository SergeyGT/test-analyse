package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DemoApplicationTests {

	@Test
    void addsNumbers() {
        assertEquals(5, new Calculator().add(2, 3));
    }

	@Test
void subtractsNumbers() {
    assertEquals(2, new Calculator().subtract(5, 3));
}
}
