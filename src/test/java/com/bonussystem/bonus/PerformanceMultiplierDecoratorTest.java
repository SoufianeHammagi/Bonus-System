package com.bonussystem.bonus;

import com.bonussystem.model.Employee;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PerformanceMultiplierDecoratorTest {

    private final BonusComponent decorator = new PerformanceMultiplierDecorator(new BaseBonus());

    @Test
    void shouldMultiplyBy08ForScore30() {
        Employee employee = new Employee("A", 0, 30, 0, 0, false);
        assertThat(decorator.calculate(employee)).isEqualTo(400.0);
    }

    @Test
    void shouldMultiplyBy10ForScore65() {
        Employee employee = new Employee("A", 0, 65, 0, 0, false);
        assertThat(decorator.calculate(employee)).isEqualTo(500.0);
    }

    @Test
    void shouldMultiplyBy15ForScore90() {
        Employee employee = new Employee("A", 0, 90, 0, 0, false);
        assertThat(decorator.calculate(employee)).isEqualTo(750.0);
    }
}
