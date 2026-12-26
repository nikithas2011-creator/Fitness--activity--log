
package service;

import model.ActivityStatus;
import model.InvalidDurationException;

public class ExceptionDemo {

    // METHOD FOR UNBOXING DURING METHOD CALL
    public static void displayCount(int count) {
        System.out.println("Method received count: " + count);
    }

    public static void main(String[] args) {

        // 1. ENUM: values()
        System.out.println("ACTIVITY STATUSES:");

        for (ActivityStatus status : ActivityStatus.values()) {
            System.out.println(status);
        }

        // 2. ENUM: valueOf()
        ActivityStatus currentStatus =
            ActivityStatus.valueOf("COMPLETED");

        System.out.println("\nCurrent status: " + currentStatus);

        // 3. WRAPPER CLASSES AND AUTOBOXING
        Integer activityCount = 5;
        Double distance = 4.5;
        Boolean completed = true;

        System.out.println("\nWRAPPER CLASSES:");

        System.out.println("Count: " + activityCount);
        System.out.println("Distance: " + distance);
        System.out.println("Completed: " + completed);

        // 4. BOXING AND UNBOXING
        int number = 10;

        Integer boxedNumber = number;
        int unboxedNumber = boxedNumber;

        System.out.println("\nBOXING AND UNBOXING:");

        System.out.println("Boxed: " + boxedNumber);
        System.out.println("Unboxed: " + unboxedNumber);

        // 5. TYPE CASTING
        System.out.println("\nTYPE CASTING:");

        double originalDistance = 4.8;
        int convertedDistance = (int) originalDistance;

        System.out.println("Original double: " + originalDistance);
        System.out.println("Converted integer: " + convertedDistance);

        // 6. BOXING AND UNBOXING IN EXPRESSIONS
        System.out.println("\nBOXING IN EXPRESSIONS:");

        Integer value = 20;

        int sum = value + 5;

        System.out.println("Sum: " + sum);

        // 7. BOXING AND UNBOXING IN METHOD CALLS
        System.out.println("\nBOXING IN METHOD CALLS:");

        Integer count = 7;

        displayCount(count);

        // 8. BOOLEAN VALIDATION
        Boolean validActivity = Boolean.valueOf("true");

        if (validActivity) {
            System.out.println("\nActivity is valid.");
        }

        // 9. CHARACTER MENU CODES
        char menuChoice = 'A';

        System.out.println("\nMENU:");

        switch (Character.toUpperCase(menuChoice)) {

            case 'A':
                System.out.println("Add Activity");
                break;

            case 'V':
                System.out.println("View Activities");
                break;

            case 'D':
                System.out.println("Delete Activity");
                break;

            default:
                System.out.println("Invalid menu choice");
        }

        // 10. CUSTOM EXCEPTION AND THROW
        System.out.println("\nCUSTOM EXCEPTION:");

        try {

            double pace =
                InvalidDurationException.calculatePace(30, 0);

            System.out.println("Pace: " + pace);

        } catch (InvalidDurationException e) {

            System.out.println("Error: " + e.getMessage());

        } finally {

            System.out.println("Pace calculation finished.");
        }

        // 11. PARSING EXCEPTION
        System.out.println("\nPARSING EXCEPTION:");

        try {

            int duration = Integer.parseInt("abc");

            System.out.println(duration);

        } catch (NumberFormatException e) {

            System.out.println("Invalid number entered.");
        }

        // 12. INDEX EXCEPTION
        System.out.println("\nINDEX EXCEPTION:");

        try {

            int[] activities = {10, 20, 30};

            System.out.println(activities[5]);

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("Invalid array index.");
        }

        // 13. NESTED EXCEPTION HANDLING
        System.out.println("\nNESTED EXCEPTION:");

        try {

            try {

                int result = 10 / 0;

                System.out.println(result);

            } catch (ArithmeticException e) {

                System.out.println("Inner catch: Division by zero.");

                throw new IllegalArgumentException(
                    "Invalid fitness calculation.", e
                );
            }

        } catch (IllegalArgumentException e) {

            System.out.println("Outer catch: " + e.getMessage());
        }

        // 14. EXCEPTION CHAINING
        System.out.println("\nEXCEPTION CHAINING:");

        try {

            try {

                throw new NumberFormatException("Invalid duration");

            } catch (NumberFormatException e) {

                throw new IllegalArgumentException(
                    "Could not process activity data.", e
                );
            }

        } catch (IllegalArgumentException e) {

            System.out.println("Main error: " + e.getMessage());

            System.out.println("Original cause: " + e.getCause());
        }

        // 15. CHECKED EXCEPTION
        System.out.println("\nCHECKED EXCEPTION:");

        try {

            Thread.sleep(100);

            System.out.println("Sleep completed.");

        } catch (InterruptedException e) {

            System.out.println("Thread interrupted.");
            Thread.currentThread().interrupt();
        }

        // 16. FINALLY
        System.out.println("\nProgram completed.");
    }
}
