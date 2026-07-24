package model.Radar;

import model.Car.Car;
import model.Rules.Fine;
import model.Rules.Violation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import Violations.ViolationRules;

public class Radar {

    private final List<Fine> _fines = new ArrayList<>();
    private final ViolationRules _violate;

    public Radar(ViolationRules violate) {
        this._violate = violate;
    }

    public void RadarCatch(Car car) {
        List<Violation> violations = _violate.exceed(car);

        if (!violations.isEmpty()) {
            Fine fine = new Fine(car.plateNumber(), violations);
            _fines.add(fine);
            System.out.println("Traffic fine for car " + fine.plateNumber());
            System.out.println("Total amount: " + fine.AllFinesAmount() + " EGP");
            System.out.println("Violations:");
            for (Violation v : fine.violations())
                System.out.println("- " + v.name() + " : " + v.fineAmount() + " EGP");
            System.out.println();
        }
    }

    public void getAllFines() {
        for (Fine fine : _fines)
            System.out.println(fine.plateNumber() + " : " + fine.AllFinesAmount() + " EGP");
    }

    public void getViolationCount() {
        Map<String, Integer> result = new HashMap<>();
        for (Fine fine : _fines)
            for (Violation v : fine.violations()) {
                //show all speed exceed in one row -_-
                String key = v.name().startsWith("speed") ? "speed exceeded" : v.name();
                result.merge(key, 1, Integer::sum);
            }
        result.forEach((rule, count) -> System.out.println(rule + " : " + count));
    }

    public List<Fine> getAll() {
        return _fines;
    }
}
