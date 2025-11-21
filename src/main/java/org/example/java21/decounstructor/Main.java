package org.example.java21.decounstructor;

public class Main {


    public static void main(String[] args) {
        //java 17
      /*  Object student = new Student("Maryam","Pishgahi" ,30);
        if (student instanceof Student st ){
            System.out.println(st.name());
            System.out.println(st.lastName());
        }*/


        //java 21
        Object student = new Student("Maryam", "Pishgahi", 30);
        if (student instanceof Student(String name , String lastName , int age)) {
            System.out.println(name);
            System.out.println(lastName);
            System.out.println(age);

        }
    }
}
