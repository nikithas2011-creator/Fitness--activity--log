
package model;

public class WalkingActivity extends AbstractActivity {

    public WalkingActivity() {
        super("Walking");
    }

    @Override
    public void displayDetails() {
        System.out.println("Walking is a simple fitness activity.");
    }
}
