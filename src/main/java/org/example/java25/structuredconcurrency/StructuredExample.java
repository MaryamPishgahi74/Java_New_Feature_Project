package org.example.java25.structuredconcurrency;

public class StructuredExample {

    static String fetchUser() throws InterruptedException {
        Thread.sleep(100);
        return "Alice";
    }

    static String fetchOrder() throws InterruptedException {
        Thread.sleep(150);
        return "Order#42";
    }

    public static void main(String[] args) throws Exception {
        try (var scope = StructuredTaskScope.<String>open()) {
            var userTask = scope.fork(StructuredExample::fetchUser);
            var orderTask = scope.fork(StructuredExample::fetchOrder);

            scope.join();  // منتظر همه tasks

            System.out.println(userTask.get() + " - " + orderTask.get());
        }
    }
}
