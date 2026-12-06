package com.vectorcast.plugins.vectorcastcoverage;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * @author Kohsuke Kawaguchi
 */
class CoverageReportTest extends AbstractVectorCASTTestBase {

    @Test
    void testLoad() throws Exception {
        CoverageReport r = new CoverageReport(null,
                getClass().getResourceAsStream("coverage.xml"));
        EnvironmentReport env = r.getChildren().get("VectorCAST_MinGW_C_TestSuite_ORDER");
        assertRatio(env.getStatementCoverage(), 23, 55);
    }

    @Test
    void testLoadMultipleReports() throws Exception {
        CoverageReport r = new CoverageReport(null,
                getClass().getResourceAsStream("coverage.xml"),
                getClass().getResourceAsStream("coverageh.xml"));


        EnvironmentReport env = r.getChildren().get("VectorCAST_MinGW_C_TestSuite_ORDER");
        assertRatio(env.getStatementCoverage(), 23, 55);

        env = r.getChildren().get("AnotherEnv");
        assertRatio(env.getStatementCoverage(), 20, 40);

    }

    @Test
    void testTreeReport() throws Exception {
        CoverageReport r = new CoverageReport(null,
                getClass().getResourceAsStream("coverage.xml"));

        EnvironmentReport env = r.getChildren().get("VectorCAST_MinGW_C_TestSuite_ORDER");
        assertRatio(env.getStatementCoverage(), 23, 55);

        UnitReport unit = env.getChildren().get("manager");
        assertRatio(unit.getStatementCoverage(), 18, 44);

        SubprogramReport sub = unit.getChildren().get("Add_Included_Dessert");
        assertRatio(sub.getStatementCoverage(), 4, 8);
    }

    @Test
    void testEmptyEnvironment() throws Exception {
        CoverageReport r = new CoverageReport(null, getClass().getResourceAsStream("coverage.xml"));

        EnvironmentReport env = r.getChildren().get("EmptyEnvironment");
        assertNotNull(env);
        assertRatio(env.getStatementCoverage(), 0, 0);
        assertFalse(env.hasChildren());
        assertFalse(env.hasChildrenStatementCoverage());

        env = r.getChildren().get("EnvironmentWithoutStatements");
        assertNotNull(env);
        assertRatio(env.getStatementCoverage(), 0, 0);
        assertTrue(env.hasChildren());
        assertFalse(env.hasChildrenStatementCoverage());
    }
}
