package com.bonussystem.bonus;

import com.bonussystem.model.Employee;

public abstract class BonusDecorator implements BonusComponent {

    protected BonusComponent wrapped;

    public BonusDecorator(BonusComponent wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public double calculate(Employee employee) {
        return wrapped.calculate(employee);
    }
}
