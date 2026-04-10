package com.bonussystem.bonus;

import com.bonussystem.model.Employee;

public class BaseBonus implements BonusComponent {

    @Override
    public double calculate(Employee employee) {
        return 500.0;
    }
}
