import java.util.ArrayList;
import java.util.HashMap;

class Radar {
    private ArrayList<Rule> rules = new ArrayList<>();

    void addRule(Rule rule) {
        rules.add(rule);
    }

    ArrayList<Violation> checkCar(Car car) {
        ArrayList<Violation> violations = new ArrayList<>();
        for (Rule rule : rules) {
            Violation v = rule.check(car);
            if (v != null) {
                violations.add(v);
            }
        }
        return violations;
    }

    void printFine(Car car, ArrayList<Violation> violations) {
        if (violations.isEmpty()) {
            System.out.println("No violations for " + car.plateNumber);
            return;
        }
        int total = 0;
        System.out.println("Traffic fine for car " + car.plateNumber);
        for (Violation v : violations) {
            System.out.println("- " + v.description + " : " + v.fine + " EGP");
            total += v.fine;
        }
        System.out.println("Total amount: " + total + " EGP");
    }

    HashMap<String, Integer> getTotalFines(ArrayList<Car> cars) {
        HashMap<String, Integer> fines = new HashMap<>();
        for (Car car : cars) {
            ArrayList<Violation> violations = checkCar(car);
            int total = 0;
            for (Violation v : violations) {
                total += v.fine;
            }
            fines.put(car.plateNumber, total);
        }
        return fines;
    }

    HashMap<String, Integer> getViolationsCount(ArrayList<Car> cars) {
        HashMap<String, Integer> counts = new HashMap<>();
        ArrayList<String> allDescriptions = new ArrayList<>();
        for (Car car : cars) {
            ArrayList<Violation> violations = checkCar(car);
            for (Violation v : violations) {
                allDescriptions.add(v.description);
            }
        }
        for (String desc : allDescriptions) {
            counts.put(desc, counts.getOrDefault(desc, 0) + 1);
        }
        return counts;
    }
}