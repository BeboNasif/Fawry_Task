import java.time.LocalDateTime;
import java.util.List;

import Violations.SeatbeltV;
import Violations.SpeedLimitV;
import Violations.ViolationRules;
import model.Car.Car;
import model.Car.CarType;
import model.Radar.Radar;
import model.Rules.Fine;
import model.Rules.Violation;

public class Main {
    public static void main(String[] args) {
        ViolationRules rules = new ViolationRules(List.of(
                new SeatbeltV(),
                new SpeedLimitV()));
        Radar radar = new Radar(rules);
        Car car = new Car("ABC1234", LocalDateTime.now(), CarType.PRIVATE, 100, false);
        radar.RadarCatch(car);
        List<Fine> fines = radar.getAll();
        int totalAmount = 0;
        for (Fine fine : fines) {
            totalAmount += fine.AllFinesAmount();
        }
        System.out.println("Traffic fine for car " + car.plateNumber());
        System.out.println("Total amount: " + totalAmount + " EGP");
        System.out.println("Violations:");
        for (Fine f : fines) {
            for (Violation v : f.violations())
                System.out.println(" - " + v.name() + " : " + v.fineAmount() + " EGP");
        }
    }

}
