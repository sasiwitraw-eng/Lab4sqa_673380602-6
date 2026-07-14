package com.health.fitness;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import com.health.fitness.HealthIndexScore.FitnessLevel;

class HealthIndexScoreTest {

    @Test
    @DisplayName("TC001: ทุกค่าอยู่ในระดับปานกลาง (Nominal Case)")
    void testTC001() {
        HealthIndexScore tester = new HealthIndexScore(35, 70, 15);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    @Test
    @DisplayName("TC002: VO2 Max อยู่ที่ขอบล่างสุด (Min)")
    void testTC002() {
        HealthIndexScore tester = new HealthIndexScore(0, 70, 15);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    @Test
    @DisplayName("TC003: VO2 Max อยู่ที่ขอบล่างสุดบวกหนึ่ง (Min+)")
    void testTC003() {
        HealthIndexScore tester = new HealthIndexScore(1, 70, 15);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    @Test
    @DisplayName("TC004: VO2 Max อยู่ที่ขอบบนสุดลบหนึ่ง (Max-)")
    void testTC004() {
        HealthIndexScore tester = new HealthIndexScore(59, 70, 15);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    @Test
    @DisplayName("TC005: VO2 Max อยู่ที่ขอบบนสุด (Max)")
    void testTC005() {
        HealthIndexScore tester = new HealthIndexScore(60, 70, 15);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    @Test
    @DisplayName("TC006: RHR อยู่ที่ขอบล่างสุด (Min)")
    void testTC006() {
        HealthIndexScore tester = new HealthIndexScore(35, 40, 15);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    @Test
    @DisplayName("TC007: RHR อยู่ที่ขอบล่างสุดบวกหนึ่ง (Min+)")
    void testTC007() {
        HealthIndexScore tester = new HealthIndexScore(35, 41, 15);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    @Test
    @DisplayName("TC008: RHR อยู่ที่ขอบบนสุดลบหนึ่ง (Max-)")
    void testTC008() {
        HealthIndexScore tester = new HealthIndexScore(35, 219, 15);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    @Test
    @DisplayName("TC009: RHR อยู่ที่ขอบบนสุด (Max)")
    void testTC009() {
        HealthIndexScore tester = new HealthIndexScore(35, 220, 15);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    @Test
    @DisplayName("TC010: HRR อยู่ที่ขอบล่างสุด (Min)")
    void testTC010() {
        HealthIndexScore tester = new HealthIndexScore(35, 70, 0);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    @Test
    @DisplayName("TC011: HRR อยู่ที่ขอบล่างสุดบวกหนึ่ง (Min+)")
    void testTC011() {
        HealthIndexScore tester = new HealthIndexScore(35, 70, 1);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    @Test
    @DisplayName("TC012: HRR อยู่ที่ขอบบนสุดลบหนึ่ง (Max-)")
    void testTC012() {
        HealthIndexScore tester = new HealthIndexScore(35, 70, 29);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    @Test
    @DisplayName("TC013: HRR อยู่ที่ขอบบนสุด (Max)")
    void testTC013() {
        HealthIndexScore tester = new HealthIndexScore(35, 70, 30);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }
}