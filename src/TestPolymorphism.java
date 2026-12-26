
import model.*;

public class TestPolymorphism {

    public static void main(String[] args) {

        AbstractActivity a1 = new WalkingActivity();
        AbstractActivity a2 = new RunningActivity();
        AbstractActivity a3 = new SpeedWalkingActivity(6.5);
        AbstractActivity a4 = new CyclingActivity();

        System.out.println("\n--- WALKING ---");
        a1.showType();
        a1.displayDetails();

        System.out.println("\n--- RUNNING ---");
        a2.showType();
        a2.displayDetails();

        System.out.println("\n--- SPEED WALKING ---");
        a3.showType();
        a3.displayDetails();

        System.out.println("\n--- CYCLING ---");
        a4.showType();
        a4.displayDetails();
    }
}
