import java.util.ArrayList;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        Radar radar = new Radar();

        radar.addRule( new TruckSpeedRule());
        radar.addRule(new PrivateCarSpeedRule());
        radar.addRule(new SeatbeltRule());

        Car car1 = new Car("ABC1234", "2026-07-23", "private", 94, false);
        Car car2 = new Car("XYZ5678", "2026-07-23", "truck", 55, true);
        Car car3 = new Car("TRK9999", "2026-07-23", "truck", 75, false);

        ArrayList<Car> cars = new ArrayList<>();
        cars.add(car1);
        cars.add(car2);
        cars.add(car3);

        for (Car car : cars) {
            ArrayList<Violation> violations = radar.checkCar(car);
            radar.printFine(car, violations);
            System.out.println();
        }

        HashMap<String, Integer> fines = radar.getTotalFines(cars);
        System.out.println("Total fines per plate: " + fines);

        HashMap<String, Integer> counts = radar.getViolationsCount(cars);
        System.out.println("Violations count: " + counts);
    }
}