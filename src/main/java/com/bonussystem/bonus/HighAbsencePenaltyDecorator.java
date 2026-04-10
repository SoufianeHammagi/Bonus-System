package com.bonussystem.bonus;

import com.bonussystem.model.Employee;

public class HighAbsencePenaltyDecorator extends BonusDecorator {

    public HighAbsencePenaltyDecorator(BonusComponent wrapped) {
        super(wrapped);
    }

    @Override
    public double calculate(Employee employee) {
        double base = super.calculate(employee);
        int absenceDays = employee.getAbsenceDays();

        if (absenceDays >= 20) {
            return base - 300;
        } else if (absenceDays >= 10) {
            return base - 150;
        }
        return base;
    }
}
