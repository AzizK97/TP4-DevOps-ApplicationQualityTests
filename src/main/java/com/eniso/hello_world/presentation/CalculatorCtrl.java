/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.eniso.hello_world.presentation;

import com.eniso.hello_world.enumeration.MathematicalOperations;
import com.eniso.hello_world.service.CalculatorService;
import javax.faces.bean.ManagedBean;

/**
 * JSF managed bean that controls the calculator UI.
 * <p>
 * Exposes the {@link Model} and the list of available operations.
 * The {@link #calculateResult()} action invokes the {@link CalculatorService}.
 * </p>
 *
 * @author Houssem
 */
@ManagedBean
public final class CalculatorCtrl {

    /** Data model exposed to the JSF view. */
    private final Model model = new Model();

    /** Service that performs the actual arithmetic. */
    private final CalculatorService service = new CalculatorService();

    /**
     * Returns the data model used by the view.
     *
     * @return the model instance
     */
    public Model getModel() {
        return model;
    }

    /**
     * Performs the calculation and stores the result in the model.
     * <p>
     * The method is bound to the "Calculate" button in the JSF page.
     * </p>
     */
    public void calculateResult() {
        getModel().setResult(
                service.result(
                        getModel().getA(),
                        getModel().getB(),
                        getModel().getOperator()));
    }

    /**
     * Returns all available mathematical operations.
     *
     * @return an array containing every {@link MathematicalOperations} value
     */
    public MathematicalOperations[] getOperations() {
        return MathematicalOperations.values();
    }

    /**
     * Data holder for the calculator UI.
     * <p>
     * Contains the two operands, the selected operator and the result string.
     * </p>
     * Data holder for the calculator UI.
     * <p>
     * Contains the two operands, the selected operator and the result string.
     * </p>
     */
    public static class Model {

        /** First operand. */
        private int a;

        /** Second operand. */
        private int b;

        /** Selected mathematical operation. */
        private MathematicalOperations operator;

        /** Result of the calculation (as a string for UI display). */
        private String result;

        /** @return the selected operator */
        public MathematicalOperations getOperator() {
            return operator;
        }

        /**
         * @param operatorValue the operation to perform
         */
        public void setOperator(final MathematicalOperations operatorValue) {
            this.operator = operatorValue;
        }

        /** @return the first operand */
        public int getA() {
            return a;
        }

        /**
         * @param aValue the first operand
         */
        public void setA(final int aValue) {
            this.a = aValue;
        }

        /** @return the second operand */
        public int getB() {
            return b;
        }

        /**
         * @param bValue the second operand
         */
        public void setB(final int bValue) {
            this.b = bValue;
        }

        /** @return the result as a display string */
        public String getResult() {
            return result;
        }

        /**
         * @param resultValue the result string to display
         */
        public void setResult(final String resultValue) {
            this.result = resultValue;
        }
    }
}
