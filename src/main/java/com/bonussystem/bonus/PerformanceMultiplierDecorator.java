package com.bonussystem.bonus;

import com.bonussystem.model.Employee;

public class PerformanceMultiplierDecorator extends BonusDecorator {

    public PerformanceMultiplierDecorator(BonusComponent wrapped) {
        super(wrapped);
    }

    @Override
    public double calculate(Employee employee) {
        double base = super.calculate(employee);
        int score = employee.getPerformanceScore();

        if (score >= 80) {
            return base * 1.5;
        } else if (score >= 50) {
            return base * 1.0;
        } else {
            return base * 0.8;
        }
    }
}
