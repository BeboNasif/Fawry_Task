package model.Car;

import java.time.LocalDateTime;

public record Car(String plateNumber,
        LocalDateTime date,
        CarType type,
        int speed,
        boolean seatbeltStatus) {
}
