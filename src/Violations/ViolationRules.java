package Violations;

import java.util.ArrayList;
import java.util.List;

import model.Car.Car;
import model.Rules.Violation;

public class ViolationRules {

    private final List<ViolationCheck> _violations;

    public ViolationRules(List<ViolationCheck> violations) {
        this._violations = violations;
    }

    public List<Violation> exceed(Car car) {
        List<Violation> violations = new ArrayList<>();
        for (ViolationCheck rules : _violations) {
            Violation violation = rules.exceed(car);

            if (violation != null) {
                violations.add(violation);
            }
        }
        return violations;
    }

}
