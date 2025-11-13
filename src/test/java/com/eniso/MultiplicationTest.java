package com.eniso;

import com.eniso.hello_world.service.CalculatorService;
import static org.junit.Assert.assertEquals;
import org.junit.Test;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author Houssem
 */
public class MultiplicationTest {

    CalculatorService service = new CalculatorService();

    @Test
    public void Test() {
        assertEquals("2.0", service.multiplication(1, 2));
        assertEquals("25.0", service.multiplication(5, 5));
    }

}
