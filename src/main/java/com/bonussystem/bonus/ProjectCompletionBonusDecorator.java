package com.bonussystem.bonus;

import com.bonussystem.model.Employee;

public class ProjectCompletionBonusDecorator extends BonusDecorator {

    public ProjectCompletionBonusDecorator(BonusComponent wrapped) {
        super(wrapped);
    }

    @Override
    public double calculate(Employee employee) {
        double base = super.calculate(employee);
        int projects = employee.getCompletedProjects();

        if (projects >= 10) {
            return base + 500;
        } else if (projects >= 5) {
            return base + 250;
        } else if (projects >= 1) {
            return base + 100;
        }
        return base;
    }
}
