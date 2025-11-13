/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.eniso.hello_world.service;

import com.eniso.hello_world.enumeration.MathematicalOperations;

/**
 * Service that performs basic arithmetic operations.
 * <p>
 * This class is not designed for extension. All operations are delegated
 * through the {@link #result(float, float, MathematicalOperations)} method.
 * </p>
 *
 * @author Houssem
 */
public final class CalculatorService {

    // Removed unused public field 'x' — was causing VisibilityModifier error
    // private int x; // keep only if used later

    /**
     * Adds two numbers and returns the result as a string.
     *
     * @param a the first operand
     * @param b the second operand
     * @return the sum as a string
     */
    public String addition(final float a, final float b) {
        return Float.toString(a + b);
    }

    /**
     * Subtracts the second number from the first.
     *
     * @param a the minuend
     * @param b the subtrahend
     * @return the difference as a string
     */
    public String subtraction(final float a, final float b) {
        return Float.toString(a - b);
    }

    /**
     * Divides the first number by the second.
     * <p>
     * Note: No division-by-zero check — caller should validate.
     * </p>
     *
     * @param a the dividend
     * @param b the divisor
     * @return the quotient as a string
     */
    public String division(final float a, final float b) {
        return Float.toString(a / b);
    }

    /**
     * Multiplies two numbers.
     *
     * @param a the first factor
     * @param b the second factor
     * @return the product as a string
     */
    public String multiplication(final float a, final float b) {
        return Float.toString(a * b);
    }

    /**
     * Performs the selected mathematical operation.
     * <p>
     * Maps {@link MathematicalOperations} to the corresponding method.
     * Returns error message if an exception occurs or operation is unknown.
     * </p>
     *
     * @param a         the first operand
     * @param b         the second operand
     * @param operation the operation to perform
     * @return the result as a string, or error message
     */
    public String result(final float a, final float b,
                         final MathematicalOperations operation) {
        try {
            switch (operation) {
                case ADDITION:
                    return addition(a, b);
                case SUBTRACTION:
                    return subtraction(a, b);
                case MULTIPLICATION:
                    return multiplication(a, b);
                case DIVISION:
                    return division(a, b);
                default:
                    return "ERROR: Unknown operator";
            }
        } catch (Exception e) {
            return "ERROR: " + e.getMessage();
        }
    }
}
