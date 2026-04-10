package com.bonussystem.bonus;

import com.bonussystem.model.Employee;

public class LowAbsenceBonusDecorator extends BonusDecorator {

    public LowAbsenceBonusDecorator(BonusComponent wrapped) {
        super(wrapped);
    }

    @Override
    public double calculate(Employee employee) {
        double base = super.calculate(employee);
        int absenceDays = employee.getAbsenceDays();

        if (absenceDays == 0) {
            return base + 200;
        } else if (absenceDays <= 3) {
            return base + 100;
        }
        return base;
    }
}
