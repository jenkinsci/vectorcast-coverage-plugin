package com.vectorcast.plugins.vectorcastcoverage;

import hudson.model.Action;
import hudson.model.FreeStyleBuild;
import hudson.model.FreeStyleProject;
import jenkins.model.TransientActionFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.jvnet.hudson.test.JenkinsRule;
import org.jvnet.hudson.test.TestExtension;
import org.jvnet.hudson.test.junit.jupiter.WithJenkins;
import org.kohsuke.stapler.StaplerRequest;
import org.kohsuke.stapler.StaplerResponse;

import javax.servlet.ServletOutputStream;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * @author Manuel Carrasco
 */
@WithJenkins
class CoverageObjectTest extends AbstractVectorCASTTestBase {

    private JenkinsRule j;

    @BeforeEach
    void beforeEach(JenkinsRule rule) {
        j = rule;
    }

    @Test
    void testSomething() {
        assertEquals(10, 5 + 5);
    }

    @Test
    void debugDoGraph() throws Exception {
        // Load your VectorCASTBuildAction the normal way
        VectorCASTBuildAction action = VectorCASTBuildAction.load(
                null,
                null,
                new VectorCASTHealthReportThresholds(
                        30, 90, 25, 80, 20, 70, 15, 60,
                        20, 70, 80, 90
                ),
                CoverageObjectTest.class.getResourceAsStream("coverage.xml")
        );

        // Create mocks for StaplerRequest and StaplerResponse
        StaplerRequest req = mock(StaplerRequest.class);
        StaplerResponse rsp = mock(StaplerResponse.class);

        // Provide width & height parameters for doGraph()
        when(req.getParameter("width")).thenReturn("500");
        when(req.getParameter("height")).thenReturn("200");

        // Capture PNG output using an OutputStream in a custom ServletOutputStream
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        ServletOutputStream out = new ServletOutputStream() {
            @Override
            public void write(int b) {
                buffer.write(b);
            }

            @Override
            public boolean isReady() {
                return true;
            }

            @Override
            public void setWriteListener(javax.servlet.WriteListener writeListener) {
                // no-op
            }
        };

        when(rsp.getOutputStream()).thenReturn(out);

        // Provide a build context because doGraph() calls getBuild()
        FreeStyleProject p = j.createFreeStyleProject();
        FreeStyleBuild build = p.scheduleBuild2(0).get();
        action.onAttached(build);   // IMPORTANT: simulates Jenkins attaching the action

        // 🔥🔥🔥 BREAKPOINT HERE to step into doGraph()
        action.doGraph(req, rsp);

        // Validate we got PNG bytes
        byte[] pngBytes = buffer.toByteArray();
        assertTrue(pngBytes.length > 0, "Graph output should not be empty");

        // Optional: write bytes to /tmp for visual inspection
        // Files.write(Paths.get("/tmp/debug_graph.png"), pngBytes);
    }

    // Register a test-only TransientActionFactory
    @TestExtension("testDoGraph")
    public static class MyFactory extends TransientActionFactory<FreeStyleProject> {

        @Override
        public Class<FreeStyleProject> type() {
            return FreeStyleProject.class;
        }

        @Override
        public Collection<? extends Action> createFor(FreeStyleProject project) {
            // Return your action here
            float oneHundy = 100.0f;
            Ratio r = new Ratio(oneHundy, oneHundy);
            Ratio vg = new Ratio(oneHundy, 0);
            VectorCASTHealthReportThresholds thresholds = new VectorCASTHealthReportThresholds(
                    80, 80, 80, 80, 80,
                    80, 80, 80,
                    80, 80, 80, 80);

            return Collections.singleton(new VectorCASTBuildAction(null, null, r, r, r, r, r, r, vg, thresholds));
        }
    }


    @Test
    void testPrintRatioTable() {
        Ratio r = null;
        StringBuilder b = new StringBuilder();

        r = new Ratio(0, 100);
        b = new StringBuilder();
        CoverageObject.printRatioTable(r, b);
        assertEquals("<table class='percentgraph' cellpadding='0px' cellspacing='0px'><tr class='percentgraph'><td width='64px' class='data'>0.0%</td><td class='percentgraph'><div class='percentgraph'><div class='greenbar' style='width: 0.0px;'><span class='text'>0/100</span></div></div></td></tr></table>", b.toString());

        r = new Ratio(51, 200);
        b = new StringBuilder();
        CoverageObject.printRatioTable(r, b);
        assertEquals("<table class='percentgraph' cellpadding='0px' cellspacing='0px'><tr class='percentgraph'><td width='64px' class='data'>25.5%</td><td class='percentgraph'><div class='percentgraph'><div class='greenbar' style='width: 25.5px;'><span class='text'>51/200</span></div></div></td></tr></table>", b.toString());

    }

    @Test
    void testPrintColumn() {
        Ratio r = null;
        StringBuilder b = new StringBuilder();
        CoverageObject.printRatioCell(true, null, b);
        assertTrue(b.toString().contains("<td align=\"center\" >-</td>"));

        r = new Ratio(0, 100);
        b = new StringBuilder();
        CoverageObject.printRatioCell(true, r, b);
        assertTrue(b.toString().contains("'nowrap red'"));

        r = new Ratio(0, 100);
        b = new StringBuilder();
        CoverageObject.printRatioCell(false, r, b);
        assertTrue(b.toString().contains("'nowrap'"));

        r = new Ratio(51, 200);
        b = new StringBuilder();
        CoverageObject.printRatioCell(false, r, b);
        assertEquals("""
                <td align="center" class='nowrap' data='025.50'>
                <table class='percentgraph' cellpadding='0px' cellspacing='0px'><tr class='percentgraph'><td width='64px' class='data'>25.5%</td><td class='percentgraph'><div class='percentgraph'><div class='greenbar' style='width: 25.5px;'><span class='text'>51/200</span></div></div></td></tr></table></td>
                """, b.toString());

    }

}
