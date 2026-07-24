public class PrivateCarSpeedRule  implements Rule {
    public Violation check(Car car) {
        if (car.carType.equals("private") && car.speed > 80) {
            return new Violation(
                    "speed of " + car.speed + " exceeded max allowed 80",
                    300
            );
        }
        return null;
    }
}
