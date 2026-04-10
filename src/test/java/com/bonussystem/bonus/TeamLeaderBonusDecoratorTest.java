package com.bonussystem.bonus;

import com.bonussystem.model.Employee;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class TeamLeaderBonusDecoratorTest {

    private final BonusComponent decorator = new TeamLeaderBonusDecorator(new BaseBonus());

    @Test
    void shouldAdd300ForTeamLeader() {
        Employee employee = new Employee("A", 0, 50, 0, 0, true);
        assertThat(decorator.calculate(employee)).isEqualTo(800.0);
    }

    @Test
    void shouldAddNoBonusForNonTeamLeader() {
        Employee employee = new Employee("A", 0, 50, 0, 0, false);
        assertThat(decorator.calculate(employee)).isEqualTo(500.0);
    }
}
