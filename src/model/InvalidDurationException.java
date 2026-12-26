package model;

public class InvalidDurationException extends Exception {

    public InvalidDurationException(String message) {
        super(message);
    }

    public static double calculatePace(
            double duration, double distance)
            throws InvalidDurationException {

        if (duration <= 0 || distance <= 0) {
            throw new InvalidDurationException(
                "Duration and distance must be greater than zero."
            );
        }

        return duration / distance;
    }
}