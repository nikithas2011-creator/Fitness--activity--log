
package model;

public class SpeedWalkingActivity extends WalkingActivity {

    private double speed;

    public SpeedWalkingActivity(double speed) {
        super();
        this.speed = speed;
    }

    @Override
    public void displayDetails() {
        System.out.println("Activity: Speed Walking");
        System.out.println("Speed: " + speed + " km/hour");
        System.out.println("Speed walking improves stamina.");
    }

    public double getSpeed() {
        return speed;
    }
}
