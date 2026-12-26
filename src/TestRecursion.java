
import model.Activity;

public class TestRecursion {
    public static void main(String[] args) {

        Activity[] activities = new Activity[3];

        activities[0] = new Activity(1, "Walking", "16-12-2026", 2, 30);
        activities[1] = new Activity(2, "Running", "16-12-2026", 3, 20);
        activities[2] = new Activity(3, "Cycling", "16-12-2026", 5, 40);

        double total = Activity.calculateTotalDuration(activities, 0);

        System.out.println("Total Duration: " + total + " minutes");
        System.out.println("Maximum Activities: " + Activity.MAX_ACTIVITIES);
    }
}
