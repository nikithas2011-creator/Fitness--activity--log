
import model.*;

public class TestReport {

    public static void main(String[] args) {

        Activity[] activities = new Activity[2];

        activities[0] = new Activity(
                1, "Walking", "16-12-2026", 2.5, 30);

        activities[1] = new Activity(
                2, "Running", "16-12-2026", 3.0, 20);

        Reportable report = new ActivityReport();

        report.generateReport(activities);
    }
}
