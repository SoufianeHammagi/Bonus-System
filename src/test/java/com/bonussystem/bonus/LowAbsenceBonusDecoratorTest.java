package com.bonussystem.bonus;

import com.bonussystem.model.Employee;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LowAbsenceBonusDecoratorTest {

    private final BonusComponent decorator = new LowAbsenceBonusDecorator(new BaseBonus());

    @Test
    void shouldAdd200For0AbsenceDays() {
        Employee employee = new Employee("A", 0, 50, 0, 0, false);
        assertThat(decorator.calculate(employee)).isEqualTo(700.0);
    }

    @Test
    void shouldAdd100For2AbsenceDays() {
        Employee employee = new Employee("A", 0, 50, 0, 2, false);
        assertThat(decorator.calculate(employee)).isEqualTo(600.0);
    }

    @Test
    void shouldAddNoBonusFor5AbsenceDays() {
        Employee employee = new Employee("A", 0, 50, 0, 5, false);
        assertThat(decorator.calculate(employee)).isEqualTo(500.0);
    }
}
