package Violations;

import model.Car.Car;
import model.Rules.Violation;

public interface ViolationCheck {
    public Violation exceed(Car car);
}
