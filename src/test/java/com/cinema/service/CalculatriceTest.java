package com.cinema.service;

import com.cinema.service.impl.CalculatriceImpl;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatriceTest {

    private CalculatriceImpl calculatrice = new CalculatriceImpl();

    @Test
    public void testAddition() {
        assertEquals(5.0, calculatrice.somme(2.0, 3.0));
    }

    @Test
    public void testMultiplication() {
        assertEquals(6.0, calculatrice.multiplication(2.0, 3.0));
    }
}