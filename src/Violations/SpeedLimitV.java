package Violations;

import model.Car.*;
import model.Rules.Violation;

public class SpeedLimitV implements ViolationCheck {
    @Override
    public Violation exceed(Car car) {
        if(car.speed() > car.type().Limit())
            return new Violation("speed of "+car.speed()+" exceeded max allowed "+ car.type().Limit(), 300);
        return null;
    }
}
