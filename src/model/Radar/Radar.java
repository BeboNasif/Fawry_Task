package model.Radar;
import model.Car.Car;
import model.Rules.*;

import java.util.List;

import Violations.ViolationRules;

import java.util.ArrayList;

public class Radar {

    private final List<Fine> _fines = new ArrayList<>();
    private final ViolationRules _violate;

    public Radar(ViolationRules violate) {
        this._violate = violate;
    }

    public void RadarCatch(Car car) {
        List<Violation> violations = _violate.exceed(car);

        if (!violations.isEmpty()) {
            _fines.add(new Fine(car.plateNumber(), violations));
        }
    }

    public List<Fine> getAll() {
        return _fines;
    }
}
