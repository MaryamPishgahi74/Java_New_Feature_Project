package org.example.java11;

public class StringSample {
    public static void main(String[] args) {

        //1--isBlank
        String test1 = "   ";
        System.out.println(test1.isBlank());
        System.out.println(test1.isEmpty());

        //2--lines
        String test2 = "test1\n test2\n test3\n test4\n test5\n test6\n test7";
        System.out.println(test2.lines().count());

        //3--strip
        String test3 = "          test3      test3    ";
        System.out.println(test3.strip());


        //4--stripLeading-- first space
        String test4 = "     test4      test4    ";
        System.out.println(test4.stripLeading());

        //4--stripTrailing-- end space
        String test5 = "     test5      test5    ";
        System.out.println(test5.stripTrailing());

        //5--repeat
        String test6 = "test6  ";
        System.out.println(test6.repeat(7));
    }


}
