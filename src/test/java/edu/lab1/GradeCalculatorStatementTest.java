package edu.lab1;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * JUnit test cases for GradeCalculator - Statement Coverage.
 *
 * Goal: Every statement in GradeCalculator.java is executed at least once.
 *
 * Statements covered:
 *  calculateAverage():
 *    - null guard           (testCalculateAverage_Null)
 *    - empty array guard    (testCalculateAverage_Empty)
 *    - loop body + return   (testCalculateAverage_Normal)
 *  classify():
 *    - branch "Xuat sac"    (testClassify_XuatSac)
 *    - branch "Gioi"        (testClassify_Gioi)
 *    - branch "Kha"         (testClassify_Kha)
 *    - branch "Trung binh"  (testClassify_TrungBinh)
 *    - branch "Yeu"         (testClassify_Yeu)
 */
public class GradeCalculatorStatementTest {

    private final GradeCalculator calc = new GradeCalculator();

    // ---------------------------------------------------------------
    // calculateAverage() - statement coverage
    // ---------------------------------------------------------------

    /** Covers: null-guard branch -> return 0.0 */
    @Test
    public void testCalculateAverage_Null() {
        assertEquals(0.0, calc.calculateAverage(null), 0.001);
    }

    /** Covers: empty-array guard -> return 0.0 */
    @Test
    public void testCalculateAverage_Empty() {
        assertEquals(0.0, calc.calculateAverage(new double[]{}), 0.001);
    }

    /** Covers: loop body (sum += score) + return sum / length */
    @Test
    public void testCalculateAverage_Normal() {
        double[] scores = {6.0, 8.0, 7.0};
        assertEquals(7.0, calc.calculateAverage(scores), 0.001);
    }

    // ---------------------------------------------------------------
    // classify() - statement coverage (one call per return statement)
    // ---------------------------------------------------------------

    /** Covers: return "Xuat sac" */
    @Test
    public void testClassify_XuatSac() {
        assertEquals("Xuat sac", calc.classify(9.5));
    }

    /** Covers: return "Gioi" */
    @Test
    public void testClassify_Gioi() {
        assertEquals("Gioi", calc.classify(8.5));
    }

    /** Covers: return "Kha" */
    @Test
    public void testClassify_Kha() {
        assertEquals("Kha", calc.classify(7.0));
    }

    /** Covers: return "Trung binh" */
    @Test
    public void testClassify_TrungBinh() {
        assertEquals("Trung binh", calc.classify(5.5));
    }

    /** Covers: return "Yeu" */
    @Test
    public void testClassify_Yeu() {
        assertEquals("Yeu", calc.classify(3.0));
    }
}
