package com.vectorcast.plugins.vectorcastcoverage;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * JUnit test for {@link Ratio}
 */
class RatioTest extends AbstractVectorCASTTestBase {

    /**
     * Tests that {@link Ratio#parseValue(String)} parses correctly float
     * numbers with either dot or comma as decimal point.
     *
     * @throws Exception
     */
    @Test
    void testParseValue() throws Exception {
        assertRatio(Ratio.parseValue("X% (1/2)"), 1.0f, 2.0f);
        assertRatio(Ratio.parseValue("X% (1,3/2)"), 1.3f, 2.0f);
        assertRatio(Ratio.parseValue("X% (1.3/2)"), 1.3f, 2.0f);
        assertRatio(Ratio.parseValue("X% (,3/2)"), 0.3f, 2.0f);
        assertRatio(Ratio.parseValue("X% (.3/2)"), 0.3f, 2.0f);
        assertRatio(Ratio.parseValue("X% (1./2)"), 1.0f, 2.0f);
        assertRatio(Ratio.parseValue("X% (1,/2)"), 1.0f, 2.0f);
        assertThrows(NumberFormatException.class, () -> Ratio.parseValue("X% (1.a/2)"), "Ratio.parseValue() should have raised NumberFormatException.");
        Ratio r = Ratio.parseValue("X% (1,3/2)");
        assertRatio(r, 1.3f, 2.0f);
        r.addValue("X% (1,3/2)");
        assertRatio(r, 2.6f, 4.0f);
    }
}