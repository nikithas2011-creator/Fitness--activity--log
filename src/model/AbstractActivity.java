
package model;

public abstract class AbstractActivity {

    protected String activityType;

    public AbstractActivity(String activityType) {
        this.activityType = activityType;
    }

    // Abstract method
    public abstract void displayDetails();

    public void showType() {
        System.out.println("Activity Type: " + activityType);
    }
}
