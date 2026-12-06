package com.vectorcast.plugins.vectorcastcoverage;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * @author Kohsuke Kawaguchi
 */
abstract class AbstractVectorCASTTestBase {

    protected final void assertRatio(Ratio r, float numerator, float denominator) {
        final float delta = 0.000001f;
        assertEquals(numerator, r.getNumerator(), delta, "Numerator doesn't match.");
        assertEquals(denominator, r.getDenominator(), delta, "Denominator doesn't match.");
    }
}
