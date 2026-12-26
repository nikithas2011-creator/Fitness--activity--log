
package model;

public class ActivityReport implements Reportable {

    // IMPLEMENTING REPORTING INTERFACE
    @Override
    public void generateReport(Activity[] activities) {

        Reportable.showReportInfo();

        ReportDetails report = new ReportDetails(activities);

        showReportTitle();

        report.display();
    }

    // PRIVATE HELPER METHOD
    private boolean isValidActivity(Activity activity) {

        return activity != null &&
               activity.getActivityType() != null &&
               !activity.getActivityType().trim().isEmpty();
    }

    // INNER CLASS
    class ReportDetails {

        private Activity[] activities;

        // Constructor
        ReportDetails(Activity[] activities) {
            this.activities = activities;
        }

        // Display report
        void display() {

            for (Activity activity : activities) {

                if (isValidActivity(activity)) {

                    System.out.println(
                        "Activity: " + activity.getActivityType()
                    );

                    System.out.println(
                        "Distance: " + activity.getDistance()
                    );

                    System.out.println(
                        "Duration: " + activity.getDuration()
                    );

                    System.out.println("----------------------");
                }
            }
        }
    }
}
