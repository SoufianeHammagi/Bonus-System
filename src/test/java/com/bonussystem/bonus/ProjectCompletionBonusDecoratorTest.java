package com.bonussystem.bonus;

import com.bonussystem.model.Employee;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ProjectCompletionBonusDecoratorTest {

    private final BonusComponent decorator = new ProjectCompletionBonusDecorator(new BaseBonus());

    @Test
    void shouldAddNoBonusFor0Projects() {
        Employee employee = new Employee("A", 0, 50, 0, 0, false);
        assertThat(decorator.calculate(employee)).isEqualTo(500.0);
    }

    @Test
    void shouldAdd100For3Projects() {
        Employee employee = new Employee("A", 0, 50, 3, 0, false);
        assertThat(decorator.calculate(employee)).isEqualTo(600.0);
    }

    @Test
    void shouldAdd250For7Projects() {
        Employee employee = new Employee("A", 0, 50, 7, 0, false);
        assertThat(decorator.calculate(employee)).isEqualTo(750.0);
    }

    @Test
    void shouldAdd500For12Projects() {
        Employee employee = new Employee("A", 0, 50, 12, 0, false);
        assertThat(decorator.calculate(employee)).isEqualTo(1000.0);
    }
}
