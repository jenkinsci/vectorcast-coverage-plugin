package com.vectorcast.plugins.vectorcastcoverage.utils;

import com.vectorcast.plugins.vectorcastcoverage.portlet.utils.Utils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedClass;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Test {@link com.vectorcast.plugins.vectorcastcoverage.portlet.utils.Utils}
 * through HudsonTestCase extension.
 *
 * @author Mauro Durante Junior &lt;Mauro.Durantejunior@sonyericsson.com&gt;
 * @author Eduardo Palazzo &lt;Eduardo.Palazzo@sonyericsson.com&gt;
 */
@ParameterizedClass
@MethodSource("data")
class UtilsParameterizedTest {

    /**
     * The value input into the system.
     */
    private final String inputValue;

    /**
     * The expected returned value.
     */
    private final int expected;

    /**
     * The object containing the input and output parameters.
     *
     * @return Collection<Object[]> a Collection containing pairs of
     * input values and the respective expected value
     * returned by the method under test.
     */
    static Collection<Object[]> data() {
        final int expectedValue = 10;
        final int aValidValue = 1;
        Object[][] data = new Object[][]{
                {null, expectedValue},
                {"", expectedValue},
                {"0", expectedValue},
                {"a", expectedValue},
                {"-1", expectedValue},
                {"1", aValidValue},};
        return Arrays.asList(data);
    }

    /**
     * Constructor to be used in this parameterized test.
     *
     * @param inputValue the value input into the system
     * @param expected   the expected returned value
     */
    UtilsParameterizedTest(String inputValue, int expected) {
        this.inputValue = inputValue;
        this.expected = expected;
    }

    /**
     * This method tests validateChartAttributes() behaviour.
     * Tests {@link com.vectorcast.plugins.vectorcastcoverage.portlet.utils.Utils#validateChartAttributes(java.lang.String, int) }.
     */
    @Test
    void testValidateCharAttributes() {
        assertEquals(expected, Utils.validateChartAttributes(inputValue, expected));
    }
}
