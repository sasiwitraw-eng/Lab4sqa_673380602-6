package com.health.fitness;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import com.health.fitness.HealthIndexScore.FitnessLevel;

class HealthIndexScoreRobustnessTest4_2 {

    // === 1. Nominal Case ===
    @Test
    @DisplayName("TC014: ทุกค่าอยู่ในระดับปานกลาง (Nominal Case)")
    void testTC014() {
        HealthIndexScore tester = new HealthIndexScore(35, 70, 15);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    // === 2. VO2 Max Boundaries (Min-, Min, Min+, Max-, Max, Max+) ===
    @Test
    @DisplayName("TC015: VO2 Max ต่ำกว่าขอบล่างสุด (Min-)")
    void testTC015() {
        assertThrows(IllegalArgumentException.class, () -> {
            new HealthIndexScore(-1, 70, 15);
        });
    }

    @Test
    @DisplayName("TC016: VO2 Max อยู่ที่ขอบล่างสุด (Min)")
    void testTC016() {
        HealthIndexScore tester = new HealthIndexScore(0, 70, 15);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    @Test
    @DisplayName("TC017: VO2 Max อยู่ที่ขอบล่างสุดบวกหนึ่ง (Min+)")
    void testTC017() {
        HealthIndexScore tester = new HealthIndexScore(1, 70, 15);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    @Test
    @DisplayName("TC018: VO2 Max อยู่ที่ขอบบนสุดลบหนึ่ง (Max-)")
    void testTC018() {
        HealthIndexScore tester = new HealthIndexScore(59, 70, 15);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    @Test
    @DisplayName("TC019: VO2 Max อยู่ที่ขอบบนสุด (Max)")
    void testTC019() {
        HealthIndexScore tester = new HealthIndexScore(60, 70, 15);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    @Test
    @DisplayName("TC020: VO2 Max เกินขอบบนสุด (Max+)")
    void testTC020() {
        HealthIndexScore tester = new HealthIndexScore(61, 70, 15);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    // === 3. RHR Boundaries (Min-, Min, Min+, Max-, Max, Max+) ===
    @Test
    @DisplayName("TC021: RHR ต่ำกว่าขอบล่างสุด (Min-)")
    void testTC021() {
        assertThrows(IllegalArgumentException.class, () -> {
            new HealthIndexScore(35, 39, 15);
        });
    }

    @Test
    @DisplayName("TC022: RHR อยู่ที่ขอบล่างสุด (Min)")
    void testTC022() {
        HealthIndexScore tester = new HealthIndexScore(35, 40, 15);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    @Test
    @DisplayName("TC023: RHR อยู่ที่ขอบล่างสุดบวกหนึ่ง (Min+)")
    void testTC023() {
        HealthIndexScore tester = new HealthIndexScore(35, 41, 15);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    @Test
    @DisplayName("TC024: RHR อยู่ที่ขอบบนสุดลบหนึ่ง (Max-)")
    void testTC024() {
        HealthIndexScore tester = new HealthIndexScore(35, 219, 15);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    @Test
    @DisplayName("TC025: RHR อยู่ที่ขอบบนสุด (Max)")
    void testTC025() {
        HealthIndexScore tester = new HealthIndexScore(35, 220, 15);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    @Test
    @DisplayName("TC026: RHR เกินขอบบนสุด (Max+)")
    void testTC026() {
        assertThrows(IllegalArgumentException.class, () -> {
            new HealthIndexScore(35, 221, 15);
        });
    }

    // === 4. HRR Boundaries (Min-, Min, Min+, Max-, Max, Max+) ===
    @Test
    @DisplayName("TC027: HRR ต่ำกว่าขอบล่างสุด (Min-)")
    void testTC027() {
        assertThrows(IllegalArgumentException.class, () -> {
            new HealthIndexScore(35, 70, -1);
        });
    }

    @Test
    @DisplayName("TC028: HRR อยู่ที่ขอบล่างสุด (Min)")
    void testTC028() {
        HealthIndexScore tester = new HealthIndexScore(35, 70, 0);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    @Test
    @DisplayName("TC029: HRR อยู่ที่ขอบล่างสุดบวกหนึ่ง (Min+)")
    void testTC029() {
        HealthIndexScore tester = new HealthIndexScore(35, 70, 1);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    @Test
    @DisplayName("TC030: HRR อยู่ที่ขอบบนสุดลบหนึ่ง (Max-)")
    void testTC030() {
        HealthIndexScore tester = new HealthIndexScore(35, 70, 29);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    @Test
    @DisplayName("TC031: HRR อยู่ที่ขอบบนสุด (Max)")
    void testTC031() {
        HealthIndexScore tester = new HealthIndexScore(35, 70, 30);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }

    @Test
    @DisplayName("TC032: HRR เกินขอบบนสุด (Max+)")
    void testTC032() {
        HealthIndexScore tester = new HealthIndexScore(35, 70, 31);
        assertEquals(FitnessLevel.STANDARD, tester.getFitnessLevel());
    }
}