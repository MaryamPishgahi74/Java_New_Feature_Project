package org.example.java11;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class NotStaticPredicateSample {

    public static void main(String[] args) {

        //Senario 1
      /*  List<String> names = Arrays.asList("mug","mouse","","pen","   ");
        long count = names.stream()
                .filter(s -> !s.isBlank())
                .count();
        System.out.println(count);*/

        //Senario 2
      List<String> names = Arrays.asList("mug","mouse","","pen","   ");
        long count = names.stream()
                .filter(Predicate.not(String::isBlank))
                .count();
        System.out.println(count);
    }
}
