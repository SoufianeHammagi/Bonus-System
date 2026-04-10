package com.bonussystem.bonus;

import com.bonussystem.model.Employee;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class SeniorityBonusDecoratorTest {

    private final BonusComponent decorator = new SeniorityBonusDecorator(new BaseBonus());

    @Test
    void shouldAddNoBonusForLessThan5Years() {
        Employee employee = new Employee("A", 4, 50, 0, 0, false);
        assertThat(decorator.calculate(employee)).isEqualTo(500.0);
    }

    @Test
    void shouldAdd150For5Years() {
        Employee employee = new Employee("A", 5, 50, 0, 0, false);
        assertThat(decorator.calculate(employee)).isEqualTo(650.0);
    }

    @Test
    void shouldAdd300For10Years() {
        Employee employee = new Employee("A", 10, 50, 0, 0, false);
        assertThat(decorator.calculate(employee)).isEqualTo(800.0);
    }

    @Test
    void shouldAdd450For15Years() {
        Employee employee = new Employee("A", 15, 50, 0, 0, false);
        assertThat(decorator.calculate(employee)).isEqualTo(950.0);
    }

    @Test
    void shouldAdd600For20Years() {
        Employee employee = new Employee("A", 20, 50, 0, 0, false);
        assertThat(decorator.calculate(employee)).isEqualTo(1100.0);
    }
}
