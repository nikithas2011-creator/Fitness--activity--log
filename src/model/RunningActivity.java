
package model;

public class RunningActivity extends AbstractActivity {

    public RunningActivity() {
        super("Running");
    }

    @Override
    public void displayDetails() {
        System.out.println("Running improves stamina and fitness.");
    }
}
