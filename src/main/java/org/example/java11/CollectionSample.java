package org.example.java11;

import java.util.Arrays;
import java.util.List;

public class CollectionSample {
    public static void main(String[] args) {
        //Senario 1
        /*List<String> names = Arrays.asList("phone","books","mug");
        Object[] objects = names.toArray();
        for (Object obj : objects){
            obj.toUpperCase();
        }*/


        //Senario 2
        List<String> names = Arrays.asList("phone", "books", "mug");
        String[] strings = names.toArray(String[]::new);
        for (String item : strings) {
            String upperCase = item.toUpperCase();
            System.out.println(upperCase);

        }
    }
}
