package com.bonussystem.bonus;

import com.bonussystem.model.Employee;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class BaseBonusTest {

    @Test
    void shouldReturnBaseBonus500() {
        BaseBonus baseBonus = new BaseBonus();
        Employee employee = new Employee("Alice", 5, 75, 3, 2, false);

        double result = baseBonus.calculate(employee);

        assertThat(result).isEqualTo(500.0);
    }
}
