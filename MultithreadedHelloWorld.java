/**
 * Project: Hello World Variations
 * Author: Molla Samser
 * Company: RSK World
 * Website: https://rskworld.in
 * Contact: +91 93305 39277
 * Support: help@rskworld.in
 * Year: 2026
 * 
 * Description: Demonstrates multithreading by printing from separate threads.
 */

public class MultithreadedHelloWorld {
    public static void main(String[] args) {
        // Create multiple threads
        Thread t1 = new Thread(() -> System.out.println("Thread 1: Hello from Molla Samser!"));
        Thread t2 = new Thread(() -> System.out.println("Thread 2: Greetings from RSK World!"));

        // Start threads
        t1.start();
        t2.start();

        System.out.println("Main Thread: Multithreading Example Started.");
    }
}
