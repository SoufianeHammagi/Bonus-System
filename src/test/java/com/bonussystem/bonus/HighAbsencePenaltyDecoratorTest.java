package com.bonussystem.bonus;

import com.bonussystem.model.Employee;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class HighAbsencePenaltyDecoratorTest {

    private final BonusComponent decorator = new HighAbsencePenaltyDecorator(new BaseBonus());

    @Test
    void shouldNotPenalizeFor5AbsenceDays() {
        Employee employee = new Employee("A", 0, 50, 0, 5, false);
        assertThat(decorator.calculate(employee)).isEqualTo(500.0);
    }

    @Test
    void shouldSubtract150For12AbsenceDays() {
        Employee employee = new Employee("A", 0, 50, 0, 12, false);
        assertThat(decorator.calculate(employee)).isEqualTo(350.0);
    }

    @Test
    void shouldSubtract300For22AbsenceDays() {
        Employee employee = new Employee("A", 0, 50, 0, 22, false);
        assertThat(decorator.calculate(employee)).isEqualTo(200.0);
    }
}
