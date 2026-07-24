package Violations;

import model.Car.Car;
import model.Rules.Violation;

public class SeatbeltV implements ViolationCheck {
    @Override
    public Violation exceed(Car car) {
        if (!car.seatbeltStatus())
            return new Violation("Seatbelt not fastened", 100);
        return null;
    }
}
