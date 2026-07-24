public class TruckSpeedRule implements Rule {
    public Violation check(Car car) {
        if (car.carType.equals("truck") && car.speed > 60) {
            return new Violation(
                    "speed of " + car.speed + " exceeded max allowed 60",
                    300
            );
        }
        return null;
    }
}
