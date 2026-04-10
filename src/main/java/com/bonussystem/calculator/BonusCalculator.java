package com.bonussystem.calculator;

import com.bonussystem.bonus.*;
import com.bonussystem.model.Employee;
import com.bonussystem.service.BonusService;

public class BonusCalculator {

    private final BonusService bonusService;

    public BonusCalculator(BonusService bonusService) {
        this.bonusService = bonusService;
    }

    public double calculateBonus(Employee employee) {
        BonusComponent chain = new HighAbsencePenaltyDecorator(
                new PerformanceMultiplierDecorator(
                        new LowAbsenceBonusDecorator(
                                new TeamLeaderBonusDecorator(
                                        new ProjectCompletionBonusDecorator(
                                                new SeniorityBonusDecorator(
                                                        new BaseBonus()
                                                )
                                        )
                                )
                        )
                )
        );

        double bonus = chain.calculate(employee);
        return applyRestrictions(bonus);
    }

    public double applyRestrictions(double bonus) {
        if (bonus > bonusService.getMaxBonus()) {
            return bonusService.getMaxBonus();
        }
        if (bonus < bonusService.getMinBonus()) {
            return bonusService.getMinBonus();
        }
        return bonus;
    }
}
