package com.vectorcast.plugins.vectorcastcoverage.utils;

import com.vectorcast.plugins.vectorcastcoverage.portlet.utils.Utils;
import hudson.model.FreeStyleProject;
import hudson.model.Job;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.jvnet.hudson.test.JenkinsRule;
import org.jvnet.hudson.test.junit.jupiter.WithJenkins;

import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Test {@link com.vectorcast.plugins.vectorcastcoverage.portlet.utils.Utils}
 * through HudsonTestCase extension.
 *
 * @author Mauro Durante Junior &lt;Mauro.Durantejunior@sonyericsson.com&gt;
 */
@WithJenkins
class UtilsHudsonTest {

    private JenkinsRule j;

    @BeforeEach
    void beforeEach(JenkinsRule rule) {
        j = rule;
    }

    /**
     * Tests {@link com.vectorcast.plugins.vectorcastcoverage.portlet.utils.Utils#getLastDate(java.util.List) }.
     *
     * @throws Exception on any exception occurrence.
     */
    @Test
    void testGetLastDate() throws Exception {
        FreeStyleProject prj = j.createFreeStyleProject("prj1");
        prj.scheduleBuild2(0).get();
        FreeStyleProject prj2 = j.createFreeStyleProject("prj2");
        prj2.scheduleBuild2(0).get();

        List<Job> jobs = new ArrayList<>();
        jobs.add(prj);
        jobs.add(prj2);

        LocalDate lastDate = Utils.getLastDate(jobs);
        assertNotNull(lastDate);
    }

    /**
     * Tests {@link com.vectorcast.plugins.vectorcastcoverage.portlet.utils.Utils#roundFLoat(int scale, int roundingMode, Float value) }.
     */
    @Test
    void testRoundFloat() {
        int scale = 1;
        RoundingMode roundingMode = RoundingMode.HALF_EVEN;
        final Float value = 9.987f;
        final Float roundedAs = 10.0f;

        assertEquals(roundedAs, Utils.roundFLoat(scale, roundingMode.ordinal(), value));
    }
}
