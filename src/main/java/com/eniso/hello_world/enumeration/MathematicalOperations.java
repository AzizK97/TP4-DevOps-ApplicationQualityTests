/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.eniso.hello_world.enumeration;


/**
 *
 * @author Houssem
 */
public enum MathematicalOperations {
    /** Addition operation. */
    ADDITION("Addition"),
    /** Subtraction operation. */
    SUBTRACTION("Subtraction"),
    /** Multiplication operation. */
    MULTIPLICATION("Multiplication"),
    /** Division operation. */
    DIVISION("Division");

    /** operation label. */
    private final String label;

    /**
     * @param labelValue enum label
     */

    MathematicalOperations(final String labelValue) {
        this.label = labelValue;
    }

    /**
     * @return label enum label
     */

    public String getLabel() {
        return label;
    }

}
