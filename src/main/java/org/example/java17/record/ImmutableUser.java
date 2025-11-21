package org.example.java17.record;

import java.util.Date;

public record ImmutableUser ( String name, Date birthDate, String lastName){

    static int age = 10;

    public static String greeting(){
        return "Hello...";
    }
}
