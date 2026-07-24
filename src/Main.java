import java.time.LocalDateTime;
import java.util.List;

import Violations.SeatbeltV;
import Violations.SpeedLimitV;
import Violations.ViolationRules;
import model.Car.Car;
import model.Car.CarType;
import model.Radar.Radar;

public class Main {
    public static void main(String[] args) {
        ViolationRules rules = new ViolationRules(List.of(
                new SeatbeltV(),
                new SpeedLimitV()));

        Radar radar = new Radar(rules);

        radar.RadarCatch(new Car("ABC1234", LocalDateTime.now(), CarType.PRIVATE, 100, false));
        radar.RadarCatch(new Car("TRK9000", LocalDateTime.now(), CarType.TRUCK, 80, true));
        radar.RadarCatch(new Car("XYZ0001", LocalDateTime.now(), CarType.PRIVATE, 75, false));


        System.out.println("==========================");
        radar.getAllFines();
        System.out.println();
        radar.getViolationCount();
    }
}