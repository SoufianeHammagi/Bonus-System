package com.bonussystem.bonus;

import com.bonussystem.model.Employee;

public class SeniorityBonusDecorator extends BonusDecorator {

    public SeniorityBonusDecorator(BonusComponent wrapped) {
        super(wrapped);
    }

    @Override
    public double calculate(Employee employee) {
        double base = super.calculate(employee);
        int years = employee.getYearsOfService();

        if (years >= 20) {
            return base + 600;
        } else if (years >= 15) {
            return base + 450;
        } else if (years >= 10) {
            return base + 300;
        } else if (years >= 5) {
            return base + 150;
        }
        return base;
    }
}
