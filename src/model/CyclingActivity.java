
package model;

public class CyclingActivity extends AbstractActivity {

    public CyclingActivity() {
        super("Cycling");
    }

    @Override
    public void displayDetails() {
        System.out.println("Cycling improves stamina and endurance.");
    }
}
