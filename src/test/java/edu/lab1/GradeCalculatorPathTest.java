package edu.lab1;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * JUnit test cases for GradeCalculator - Path / Branch Coverage.
 *
 * Goal: Every independent path through each method is exercised.
 *
 * === calculateAverage() paths ===
 *  Path A: scores == null                  -> return 0.0
 *  Path B: scores.length == 0              -> return 0.0
 *  Path C: scores has 1 element            -> loop runs once, returns value
 *  Path D: scores has multiple elements    -> loop runs N times, returns avg
 *
 * === classify() paths ===
 *  Path 1: average >= 9.0                  -> "Xuat sac"
 *  Path 2: 8.0 <= average < 9.0           -> "Gioi"
 *  Path 3: 6.5 <= average < 8.0           -> "Kha"
 *  Path 4: 5.0 <= average < 6.5           -> "Trung binh"
 *  Path 5: average < 5.0                  -> "Yeu"
 *
 * Boundary values are also tested to strengthen branch coverage.
 */
public class GradeCalculatorPathTest {

    private final GradeCalculator calc = new GradeCalculator();

    // ---------------------------------------------------------------
    // calculateAverage() - path coverage
    // ---------------------------------------------------------------

    /** Path A: null input -> guard fires immediately */
    @Test
    public void testCalcAvg_PathA_Null() {
        assertEquals(0.0, calc.calculateAverage(null), 0.001);
    }

    /** Path B: empty array -> guard fires immediately */
    @Test
    public void testCalcAvg_PathB_Empty() {
        assertEquals(0.0, calc.calculateAverage(new double[]{}), 0.001);
    }

    /** Path C: single element -> loop body executes exactly once */
    @Test
    public void testCalcAvg_PathC_SingleElement() {
        assertEquals(7.5, calc.calculateAverage(new double[]{7.5}), 0.001);
    }

    /** Path D: multiple elements -> loop body executes N times */
    @Test
    public void testCalcAvg_PathD_MultipleElements() {
        double[] scores = {5.0, 7.0, 9.0};
        assertEquals(7.0, calc.calculateAverage(scores), 0.001);
    }

    // ---------------------------------------------------------------
    // classify() - path coverage (including exact boundary values)
    // ---------------------------------------------------------------

    /** Path 1 - nominal: well above 9.0 */
    @Test
    public void testClassify_Path1_XuatSac_Nominal() {
        assertEquals("Xuat sac", calc.classify(9.5));
    }

    /** Path 1 - boundary: exactly 9.0 */
    @Test
    public void testClassify_Path1_XuatSac_Boundary() {
        assertEquals("Xuat sac", calc.classify(9.0));
    }

    /** Path 2 - nominal: 8.5 */
    @Test
    public void testClassify_Path2_Gioi_Nominal() {
        assertEquals("Gioi", calc.classify(8.5));
    }

    /** Path 2 - lower boundary: exactly 8.0 */
    @Test
    public void testClassify_Path2_Gioi_Boundary() {
        assertEquals("Gioi", calc.classify(8.0));
    }

    /** Path 3 - nominal: 7.0 */
    @Test
    public void testClassify_Path3_Kha_Nominal() {
        assertEquals("Kha", calc.classify(7.0));
    }

    /** Path 3 - lower boundary: exactly 6.5 */
    @Test
    public void testClassify_Path3_Kha_Boundary() {
        assertEquals("Kha", calc.classify(6.5));
    }

    /** Path 4 - nominal: 5.5 */
    @Test
    public void testClassify_Path4_TrungBinh_Nominal() {
        assertEquals("Trung binh", calc.classify(5.5));
    }

    /** Path 4 - lower boundary: exactly 5.0 */
    @Test
    public void testClassify_Path4_TrungBinh_Boundary() {
        assertEquals("Trung binh", calc.classify(5.0));
    }

    /** Path 5 - nominal: well below 5.0 */
    @Test
    public void testClassify_Path5_Yeu_Nominal() {
        assertEquals("Yeu", calc.classify(2.0));
    }

    /** Path 5 - upper boundary: just under 5.0 */
    @Test
    public void testClassify_Path5_Yeu_Boundary() {
        assertEquals("Yeu", calc.classify(4.9));
    }
}
