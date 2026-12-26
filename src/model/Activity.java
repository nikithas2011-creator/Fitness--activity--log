
package model;

public class Activity {

    private int activityId;
    private String activityType;
    private String date;
    private double distance;
    private double duration;

    // Static counter
    private static int activityCount = 0;

    // Constructor
    public Activity(int activityId, String activityType,
                    String date, double distance, double duration) {
        this.activityId = activityId;
        this.activityType = activityType;
        this.date = date;
        this.distance = distance;
        this.duration = duration;

        activityCount++;
    }

    // Getters
    public int getActivityId() {
        return activityId;
    }

    public String getActivityType() {
        return activityType;
    }

    public String getDate() {
        return date;
    }

    public double getDistance() {
        return distance;
    }

    public double getDuration() {
        return duration;
    }

    // Setters
    public void setActivityType(String activityType) {
        this.activityType = activityType;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    // Method overloading - Method 1
    public void displayActivity() {
        System.out.println("Activity: " + activityType);
    }

    // Method overloading - Method 2
    public void displayActivity(boolean showDetails) {
        System.out.println("Activity: " + activityType);

        if (showDetails) {
            System.out.println("Date: " + date);
            System.out.println("Distance: " + distance);
            System.out.println("Duration: " + duration);
        }
    }

    // Static counter method
    public static int getActivityCount() {
        return activityCount;
    }

    // Existing methods
    public double calculatePace() {
        if (distance <= 0) {
            return 0;
        }
        return duration / distance;
    }

    public boolean hasPace() {
        return distance > 0;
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
// RECURSIVE METHOD TO COUNT ACTIVITIES
public static int countActivities(
        Activity[] activities, int index) {

    if (index >= activities.length ||
        activities[index] == null) {
        return 0;
    }

    return 1 + countActivities(activities, index + 1);
}
}