
package service;

import model.Activity;

public class ThreadTest {

    public static void main(String[] args) {

        ActivityService service = new ActivityService();

        Activity[] activities = service.getAllActivities();

        SummaryThread thread1 = new SummaryThread(
            "WeeklyActivityThread",
            activities,
            false
        );

        SummaryThread thread2 = new SummaryThread(
            "DistanceSummaryThread",
            activities,
            true
        );

        // Set priority
        thread1.setPriority(Thread.NORM_PRIORITY);
        thread2.setPriority(Thread.MAX_PRIORITY);

        // Display initial states
        System.out.println("Before starting:");

        System.out.println(thread1.getState());
        System.out.println(thread2.getState());

        // Start threads
        thread1.start();
        thread2.start();

        // Check if threads are alive
        System.out.println(
            "Thread 1 alive: " + thread1.isAlive()
        );

        System.out.println(
            "Thread 2 alive: " + thread2.isAlive()
        );

        try {

            // Wait for both threads
            thread1.join();
            thread2.join();

        } catch (InterruptedException e) {

            System.out.println("Thread interrupted!");

            Thread.currentThread().interrupt();
        }

        System.out.println("\nAfter completion:");

        System.out.println(thread1.getState());
        System.out.println(thread2.getState());

        System.out.println("Both threads completed!");
    }
}
