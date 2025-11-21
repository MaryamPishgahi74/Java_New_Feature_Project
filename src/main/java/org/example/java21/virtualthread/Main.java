package org.example.java21.virtualthread;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        Thread thread = Thread.ofVirtual().start(() -> System.out.println("Hello World"));

        thread.join();
    }
}
