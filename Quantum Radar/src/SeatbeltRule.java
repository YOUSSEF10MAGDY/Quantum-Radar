public class SeatbeltRule implements Rule {
    public Violation check(Car car) {
        if (!car.seatbeltFastened) {
            return new Violation(
                    "Seatbelt not FASTNED",
                    100
            );
        }
        return null;
    }
}
