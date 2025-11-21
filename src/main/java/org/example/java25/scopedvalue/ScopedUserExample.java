package org.example.java25.scopedvalue;

public class ScopedUserExample {

    static final ScopedValue<String> USER = ScopedValue.newInstance();

    public static void main(String[] args) throws InterruptedException {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            executor.submit(() -> ScopedValue.where(USER, "Alice").run(() -> {
                System.out.println("Thread: " + Thread.currentThread().getName());
                System.out.println("User: " + USER.get());
            }));

            executor.submit(() -> ScopedValue.where(USER, "Bob").run(() -> {
                System.out.println("Thread: " + Thread.currentThread().getName());
                System.out.println("User: " + USER.get());
            }));

            Thread.sleep(200);  // منتظر تموم شدن threads
        }
    }
}
