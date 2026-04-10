package com.bonussystem.bonus;

import com.bonussystem.model.Employee;

public class TeamLeaderBonusDecorator extends BonusDecorator {

    public TeamLeaderBonusDecorator(BonusComponent wrapped) {
        super(wrapped);
    }

    @Override
    public double calculate(Employee employee) {
        double base = super.calculate(employee);
        if (employee.isTeamLeader()) {
            return base + 300;
        }
        return base;
    }
}
