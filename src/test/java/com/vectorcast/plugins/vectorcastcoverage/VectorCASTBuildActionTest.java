package com.vectorcast.plugins.vectorcastcoverage;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * @author Kohsuke Kawaguchi
 */
class VectorCASTBuildActionTest extends AbstractVectorCASTTestBase {

    @Test
    void testLoadReport1a() throws Exception {
        VectorCASTBuildAction r = VectorCASTBuildAction.load(null, null,
                new VectorCASTHealthReportThresholds(30, 90, 25, 80, 20, 70, 15, 60, 20, 70, 80, 90),
                VectorCASTBuildActionTest.class.getResourceAsStream("coverage.xml"));
        assertEquals(26, r.Branch.getPercentage());
        assertRatio(r.Statement, 23, 55);
        assertRatio(r.Branch, 13, 50);
        assertRatio(r.MCDC, 1, 12);
        assertRatio(r.Complexity, 17, 0);
        assertNull(r.Function);
        assertEquals("Coverage: Statement 23/55 (42%). Branch 13/50 (26%). MC/DC 1/12 (8%).   ",
                r.getBuildHealth().getDescription());
    }

    @Test
    void testLoadReport1b() throws Exception {
        VectorCASTBuildAction r = VectorCASTBuildAction.load(null, null,
                new VectorCASTHealthReportThresholds(30, 90, 25, 80, 20, 70, 15, 60, 20, 70, 80, 90),
                VectorCASTBuildActionTest.class.getResourceAsStream("coverage.xml"));
        assertEquals(26, r.Branch.getPercentage());
        assertRatio(r.Statement, 23, 55);
        assertRatio(r.Branch, 13, 50);
        assertRatio(r.MCDC, 1, 12);
        assertRatio(r.Complexity, 17, 0);
        assertNull(r.Function);
        assertEquals("Coverage: Statement 23/55 (42%). Branch 13/50 (26%). MC/DC 1/12 (8%).   ",
                r.getBuildHealth().getDescription());
    }

    @Test
    void testLoadReport2() throws Exception {
        VectorCASTBuildAction r = VectorCASTBuildAction.load(null, null,
                new VectorCASTHealthReportThresholds(30, 90, 25, 80, 20, 70, 15, 60, 20, 70, 80, 90),
                VectorCASTBuildActionTest.class.getResourceAsStream("coverageh.xml"));
        assertEquals(50, r.Statement.getPercentage());
        assertEquals(25, r.Branch.getPercentage());
        assertRatio(r.Statement, 20, 40);
        assertRatio(r.Branch, 4, 16);
        assertRatio(r.MCDC, 1, 5);
        assertRatio(r.Complexity, 19, 0);
        assertNull(r.Function);
        assertEquals("Coverage: Statement 20/40 (50%). Branch 4/16 (25%). MC/DC 1/5 (20%).   ",
                r.getBuildHealth().getDescription());
    }

    @Test
    void testLoadMultipleReports() throws Exception {
        VectorCASTBuildAction r = VectorCASTBuildAction.load(null, null,
                new VectorCASTHealthReportThresholds(30, 90, 25, 80, 20, 70, 15, 60, 20, 70, 80, 90),
                VectorCASTBuildActionTest.class.getResourceAsStream("coverage.xml"),
                VectorCASTBuildActionTest.class.getResourceAsStream("coverageh.xml"));
        assertEquals(45, r.Statement.getPercentage());
        assertEquals(26, r.Branch.getPercentage());
        assertRatio(r.Statement, 43, 95);
        assertRatio(r.Branch, 17, 66);
        assertRatio(r.MCDC, 2, 17);
        assertRatio(r.Complexity, 36, 0);
        assertNull(r.Function);
        assertEquals("Coverage: Statement 43/95 (45%). Branch 17/66 (26%). MC/DC 2/17 (12%).   ",
                r.getBuildHealth().getDescription());
    }
}
