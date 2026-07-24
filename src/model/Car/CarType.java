package model.Car;

public enum CarType {
    TRUCK(60),
    PRIVATE(80),
    BUS(60),
    OTHER(70);

    private final int _limit;

    CarType(int limit) {
        this._limit = limit;
    }

    public int Limit() {
        return _limit;
    }
}
