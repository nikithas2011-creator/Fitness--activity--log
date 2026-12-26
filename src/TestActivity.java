
import model.Activity;

public class TestActivity {
    public static void main(String[] args) {

        Activity a1 = new Activity(1, "Walking", "16-12-2026", 2.5, 30);
        Activity a2 = new Activity(2, "Running", "16-12-2026", 3.0, 20);

        a1.displayActivity();
        a2.displayActivity(true);

        System.out.println("Total Activities: "
                + Activity.getActivityCount());
    }

// Final limit
public static final int MAX_ACTIVITIES = 100;

// Recursive method
public static double calculateTotalDuration(
        Activity[] activities, int index) {

    if (index >= activities.length || activities[index] == null) {
        return 0;
    }

    return activities[index].getDuration()
            + calculateTotalDuration(activities, index + 1);
}
}