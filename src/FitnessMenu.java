
import java.util.Scanner;
import model.Activity;
import service.ActivityService;
import service.SummaryThread;

public class FitnessMenu {

    static Scanner sc = new Scanner(System.in);
    static ActivityService service = new ActivityService();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== FITNESS ACTIVITY LOG =====");
            System.out.println("1. Add Activity");
            System.out.println("2. Search Activity");
            System.out.println("3. Update Activity");
            System.out.println("4. Delete Activity");
            System.out.println("5. Display All Activities");
            System.out.println("6. Display Dashboard");
            System.out.println("7. Calculate Pace");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {

                case 1:
                    addActivity();
                    break;

                case 2:
                    searchActivity();
                    break;

                case 3:
                    updateActivity();
                    break;

                case 4:
                    deleteActivity();
                    break;

                case 5:
                    displayActivities();
                    break;

                case 6:
                    displayDashboard();
                    break;

                case 7:
                    calculatePace();
                    break;

                case 0:
                    System.out.println(
                        "Thank you for using Fitness Activity Log!"
                    );
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 0);
    }

    // ADD ACTIVITY
    static void addActivity() {

        System.out.print("Enter activity type: ");
        String type = sc.nextLine();

        System.out.print("Enter date (yyyy-MM-dd): ");
        String date = sc.nextLine();

        System.out.print("Enter distance: ");
        double distance = readDouble();

        System.out.print("Enter duration: ");
        double duration = readDouble();

        if (service.addActivity(type, date, distance, duration)) {
            System.out.println("Activity added successfully!");
        } else {
            System.out.println(
                "Unable to add activity. Check your details."
            );
        }
    }

    // SEARCH ACTIVITY BY ID OR TYPE
    static void searchActivity() {

        System.out.println("1. Search by ID");
        System.out.println("2. Search by Activity Type");
        System.out.print("Enter choice: ");

        int option = readInt();
        Activity a = null;

        if (option == 1) {

            System.out.print("Enter Activity ID: ");
            int id = readInt();

            a = service.searchActivity(id);

        } else if (option == 2) {

            System.out.print("Enter Activity Type: ");
            String type = sc.nextLine();

            a = service.searchActivity(type);

        } else {
            System.out.println("Invalid search choice.");
            return;
        }

        if (a != null) {
            showActivity(a);
        } else {
            System.out.println("Activity not found.");
        }
    }

    // UPDATE ACTIVITY
    static void updateActivity() {

        System.out.print("Enter Activity ID to update: ");
        int id = readInt();

        Activity a = service.searchActivity(id);

        if (a == null) {
            System.out.println("Activity not found.");
            return;
        }

        System.out.print("Enter new activity type: ");
        String type = sc.nextLine();

        System.out.print("Enter new date (yyyy-MM-dd): ");
        String date = sc.nextLine();

        System.out.print("Enter new distance: ");
        double distance = readDouble();

        System.out.print("Enter new duration: ");
        double duration = readDouble();

        if (service.updateActivity(id, type, date, distance, duration)) {
            System.out.println("Activity updated successfully!");
        } else {
            System.out.println("Unable to update activity.");
        }
    }

    // DELETE ACTIVITY
    static void deleteActivity() {

        System.out.print("Enter Activity ID to delete: ");
        int id = readInt();

        if (service.deleteActivity(id)) {
            System.out.println("Activity deleted successfully!");
        } else {
            System.out.println("Activity not found.");
        }
    }

    // DISPLAY ALL ACTIVITIES
    static void displayActivities() {

        Activity[] activities = service.getAllActivities();

        if (activities.length == 0) {
            System.out.println("No activities available.");
            return;
        }

        System.out.println("\n===== ALL ACTIVITIES =====");

        for (Activity a : activities) {
            showActivity(a);
        }
    }
//display dashboard with threads
static void displayDashboard() {

    Activity[] activities = service.getAllActivities();

    SummaryThread distanceThread =
        new SummaryThread("Distance Summary", activities, true);

    SummaryThread activityThread =
        new SummaryThread("Weekly Activity Summary", activities, false);

    // Set thread priorities
    distanceThread.setPriority(Thread.NORM_PRIORITY);
    activityThread.setPriority(Thread.MAX_PRIORITY);

    // Inspect threads before starting
    System.out.println("\n--- THREAD INFORMATION ---");

    System.out.println("Distance Thread State: "
            + distanceThread.getState());

    System.out.println("Distance Thread Priority: "
            + distanceThread.getPriority());

    System.out.println("Distance Thread Alive: "
            + distanceThread.isAlive());

    System.out.println("Activity Thread State: "
            + activityThread.getState());

    System.out.println("Activity Thread Priority: "
            + activityThread.getPriority());

    System.out.println("Activity Thread Alive: "
            + activityThread.isAlive());

    // Start both threads
    distanceThread.start();
    activityThread.start();

    // Inspect after starting
    System.out.println("\n--- AFTER STARTING ---");

    System.out.println("Distance Thread State: "
            + distanceThread.getState());

    System.out.println("Distance Thread Alive: "
            + distanceThread.isAlive());

    System.out.println("Activity Thread State: "
            + activityThread.getState());

    System.out.println("Activity Thread Alive: "
            + activityThread.isAlive());

    // Wait for both threads to finish
    try {
        distanceThread.join();
        activityThread.join();

        System.out.println("\nBoth threads completed.");

    } catch (InterruptedException e) {
        System.out.println("Thread interrupted.");
        Thread.currentThread().interrupt();
    }

    // Final inspection
    System.out.println("Distance Thread Final State: "
            + distanceThread.getState());

    System.out.println("Activity Thread Final State: "
            + activityThread.getState());
}

    // DISPLAY ONE ACTIVITY
    static void showActivity(Activity a) {

        System.out.println("\nActivity ID: " + a.getActivityId());
        System.out.println("Type: " + a.getActivityType());
        System.out.println("Date: " + a.getDate());
        System.out.println("Distance: " + a.getDistance());
        System.out.println("Duration: " + a.getDuration());
        System.out.println("---------------------------");
    }

    // READ INTEGER
    static int readInt() {

        while (true) {
            try {
                int value = Integer.parseInt(sc.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    // READ DECIMAL NUMBER
    static double readDouble() {

        while (true) {
            try {
                double value = Double.parseDouble(sc.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    // CALCULATE PACE
// CALCULATE PACE USING ACTIVITY ID
static void calculatePace() {

    System.out.print("Enter Activity ID: ");
    int id = readInt();

    Activity a = service.searchActivity(id);

    if (a == null) {
        System.out.println("Activity not found.");
        return;
    }

    if (a.hasPace()) {
        System.out.printf(
            "Activity Pace: %.2f min/km%n",
            a.calculatePace()
        );
    } else {
        System.out.println(
            "Pace is not applicable for this activity."
        );
    }
}
}
