package com.bonussystem.calculator;

import com.bonussystem.model.Employee;
import com.bonussystem.service.BonusService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BonusCalculatorTest {

    @Mock
    BonusService bonusService;

    BonusCalculator calculator;

    @BeforeEach
    void setUp() {
        lenient().when(bonusService.getMaxBonus()).thenReturn(3000.0);
        lenient().when(bonusService.getMinBonus()).thenReturn(100.0);
        calculator = new BonusCalculator(bonusService);
    }

    @Test
    void shouldCalculateBonusForStandardEmployee() {
        // 5 years → +150, score 75 → ×1.0, 3 projects → +100, 2 absence days → +100 (low absence), not team leader
        // Base: 500 + 150 (seniority) + 100 (projects) + 0 (no team leader) + 100 (low absence) = 850
        // Performance: 850 × 1.0 = 850
        // High absence penalty: 0 (2 days < 10)
        // Total: 850
        Employee employee = new Employee("Standard", 5, 75, 3, 2, false);
        double bonus = calculator.calculateBonus(employee);
        assertThat(bonus).isEqualTo(850.0);
    }

    @Test
    void shouldCalculateBonusForHighPerformer() {
        // 10 years → +300, score 95 → ×1.5, 12 projects → +500, 0 absence days → +200, team leader → +300
        // Base: 500 + 300 + 500 + 300 + 200 = 1800
        // Performance: 1800 × 1.5 = 2700
        // High absence penalty: 0
        // Total: 2700
        Employee employee = new Employee("HighPerf", 10, 95, 12, 0, true);
        double bonus = calculator.calculateBonus(employee);
        assertThat(bonus).isEqualTo(2700.0);
    }

    @Test
    void shouldCapBonusAtMaximum() {
        // 20 years → +600, score 95 → ×1.5, 12 projects → +500, 0 absence → +200, team leader → +300
        // Base: 500 + 600 + 500 + 300 + 200 = 2100
        // Performance: 2100 × 1.5 = 3150
        // High absence penalty: 0
        // Capped at 3000
        Employee employee = new Employee("MaxBonus", 20, 95, 12, 0, true);
        double bonus = calculator.calculateBonus(employee);
        assertThat(bonus).isEqualTo(3000.0);
    }

    @Test
    void shouldRaiseBonusToMinimum() {
        // 0 years → +0, score 30 → ×0.8, 0 projects → +0, 22 absence days → −300, not team leader
        // Base: 500 + 0 + 0 + 0 + 0 = 500
        // Performance: 500 × 0.8 = 400
        // High absence penalty: −300
        // Total: 100 (raised to min)
        Employee employee = new Employee("LowBonus", 0, 30, 0, 22, false);
        double bonus = calculator.calculateBonus(employee);
        assertThat(bonus).isEqualTo(100.0);
    }

    @Test
    void shouldCallGetMaxBonusAtLeastOnce() {
        Employee employee = new Employee("Verify", 5, 75, 3, 2, false);
        calculator.calculateBonus(employee);
        verify(bonusService, atLeastOnce()).getMaxBonus();
    }
}
