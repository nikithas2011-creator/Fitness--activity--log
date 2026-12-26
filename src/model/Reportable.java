
package model;

public interface Reportable {

    // Abstract method
    void generateReport(Activity[] activities);

    // Default method
    default void showReportTitle() {
        System.out.println("===== FITNESS ACTIVITY REPORT =====");
    }

    // Static method
    static void showReportInfo() {
        System.out.println("Fitness Activity Summary Report");
    }
}
