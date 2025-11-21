package org.example.java17.record;

import java.time.Instant;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        User user = new User("mary", Date.from(Instant.now()),"pishgahi");
       // user.setName("maryam");
        System.out.println(user);



        ImmutableUser immutableUser = new ImmutableUser("maryam2",null,"pishgahi2");
        System.out.println(immutableUser);
        System.out.println(ImmutableUser.age);
        System.out.println(ImmutableUser.greeting());
    }
}
