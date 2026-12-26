
package service;

import model.Activity;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class SummaryThread extends Thread {

    private Activity[] activities;
    private boolean distanceSummary;

    private int activityCount;
    private double totalDuration;
    private double totalDistance;

    public SummaryThread(String name, Activity[] activities,
                         boolean distanceSummary) {
        super(name);
        this.activities = activities;
        this.distanceSummary = distanceSummary;
    }

    @Override
    public void run() {

        activityCount = 0;
        totalDuration = 0;
        totalDistance = 0;

        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);

        Date weekStart = calendar.getTime();

        SimpleDateFormat sdf =
            new SimpleDateFormat("yyyy-MM-dd");

        for (Activity activity : activities) {

            if (activity != null) {

                try {
                    Date activityDate =
                        sdf.parse(activity.getDate());

                    if (distanceSummary ||
                        !activityDate.before(weekStart)) {

                        activityCount++;
                        totalDuration += activity.getDuration();
                        totalDistance += activity.getDistance();
                    }

                } catch (Exception e) {
                    System.out.println("Invalid activity date.");
                }
            }
        }

        synchronized (System.out) {

            System.out.println("\n--- " + getName() + " ---");

            if (distanceSummary) {
                System.out.println(
                    "Total Distance: " + totalDistance + " km"
                );
            } else {
                System.out.println(
                    "Weekly Activities: " + activityCount
                );

                System.out.println(
                    "Weekly Duration: " + totalDuration + " minutes"
                );
            }
        }
    }
}
