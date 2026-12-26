
package service;

import model.Activity;
import java.io.*;

public class ActivityService {

    private Activity[] activities =
            new Activity[Activity.MAX_ACTIVITIES];

    private int count = 0;
    private int nextId = 1;

    private final String FILE_NAME = "activities.txt";

    // CONSTRUCTOR
    public ActivityService() {
        loadActivities();
    }

    // Validate distance according to the selected activity.
    // Yoga and Weight Training do not use distance.
    // Other allows distance to be optional.
    private boolean isValidActivityDetails(String type, String date,
                                           double distance, double duration) {
        if (type == null || type.trim().isEmpty()
                || date == null
                || !date.matches("\\d{4}-\\d{2}-\\d{2}")
                || Double.isNaN(distance) || Double.isInfinite(distance)
                || Double.isNaN(duration) || Double.isInfinite(duration)
                || distance < 0 || duration <= 0) {
            return false;
        }

        String activityType = type.trim();

        if ("Yoga".equalsIgnoreCase(activityType)
                || "Weight Training".equalsIgnoreCase(activityType)
                || "Other".equalsIgnoreCase(activityType)) {
            return true;
        }

        return distance > 0;
    }

    // ADD ACTIVITY
    public boolean addActivity(String type, String date,
                               double distance, double duration) {

        if (count >= activities.length ||
            !isValidActivityDetails(type, date, distance, duration)) {

            return false;
        }

        activities[count] = new Activity(
            nextId++, type, date, distance, duration
        );

        count++;

        saveActivities();
        return true;
    }

    // SEARCH ACTIVITY BY ID
    public Activity searchActivity(int id) {

        for (int i = 0; i < count; i++) {

            if (activities[i].getActivityId() == id) {
                return activities[i];
            }
        }

        return null;
    }

    // SEARCH ACTIVITY BY TYPE (METHOD OVERLOADING)
    public Activity searchActivity(String type) {

        if (type == null) {
            return null;
        }

        for (int i = 0; i < count; i++) {

            if (activities[i].getActivityType()
                    .equalsIgnoreCase(type)) {

                return activities[i];
            }
        }

        return null;
    }

    // UPDATE ACTIVITY
    public boolean updateActivity(int id, String type, String date,
                                  double distance, double duration) {

        Activity activity = searchActivity(id);

        if (activity == null ||
            !isValidActivityDetails(type, date, distance, duration)) {

            return false;
        }

        activity.setActivityType(type);
        activity.setDate(date);
        activity.setDistance(distance);
        activity.setDuration(duration);

        saveActivities();
        return true;
    }

    // DELETE ACTIVITY
    public boolean deleteActivity(int id) {

        for (int i = 0; i < count; i++) {

            if (activities[i].getActivityId() == id) {

                for (int j = i; j < count - 1; j++) {
                    activities[j] = activities[j + 1];
                }

                activities[count - 1] = null;
                count--;

                saveActivities();
                return true;
            }
        }

        return false;
    }

    // GET ALL ACTIVITIES
    public Activity[] getAllActivities() {

        Activity[] result = new Activity[count];

        for (int i = 0; i < count; i++) {
            result[i] = activities[i];
        }

        return result;
    }

    // GET ACTIVITY COUNT
    public int getActivityCount() {
        return count;
    }

    // CALCULATE TOTAL DISTANCE
    public double calculateTotalDistance() {

        double total = 0;

        for (int i = 0; i < count; i++) {
            total += activities[i].getDistance();
        }

        return total;
    }

    // CALCULATE TOTAL DURATION
    public double calculateTotalDuration() {

        double total = 0;

        for (int i = 0; i < count; i++) {
            total += activities[i].getDuration();
        }

        return total;
    }

    // SAVE ACTIVITIES TO FILE
    private void saveActivities() {

        System.out.println("Saving file at: " +
    new File(FILE_NAME).getAbsolutePath());

        try (PrintWriter writer = new PrintWriter(
                new FileWriter(FILE_NAME))) {

            for (int i = 0; i < count; i++) {

                Activity a = activities[i];

                writer.println(
                    a.getActivityId() + "|" +
                    a.getActivityType() + "|" +
                    a.getDate() + "|" +
                    a.getDistance() + "|" +
                    a.getDuration()
                );
            }

        } catch (Exception e) {

            System.out.println(
                "Error saving activities: " + e.getMessage()
            );
        }
    }

    // LOAD ACTIVITIES FROM FILE
    private void loadActivities() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(
                new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null &&
                   count < activities.length) {

                try {

                    String[] data = line.split("\\|");

                    if (data.length != 5) {
                        continue;
                    }

                    int id = Integer.parseInt(data[0]);
                    String type = data[1];
                    String date = data[2];
                    double distance = Double.parseDouble(data[3]);
                    double duration = Double.parseDouble(data[4]);

                    if (id <= 0 || !isValidActivityDetails(type, date, distance, duration)) {
                        continue;
                    }
                    activities[count] = new Activity(
                        id, type, date, distance, duration
                    );

                    count++;

                    if (id >= nextId) {
                        nextId = id + 1;
                    }

                } catch (Exception e) {
                    // Skip invalid records
                }
            }

        } catch (Exception e) {

            System.out.println(
                "Error loading activities: " + e.getMessage()
            );
        }
    }
}
