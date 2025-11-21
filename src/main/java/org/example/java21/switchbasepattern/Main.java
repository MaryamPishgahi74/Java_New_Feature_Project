package org.example.java21.switchbasepattern;

public class Main {

    public static void main(String[] args) {
        Object student = new Student("Maryam" ,"Pishgahi");
        Object teacher = new Student("tch" ,"last name");
        Object student1 = null;

       /* if (student instanceof Student st){
            //...
        }*/


        switch (student){
            case Student st:
                System.out.println(st.name());
                break;
            case Teacher tch:
                System.out.println(tch.lastName());
                break;
            default:
                System.out.println("default...");
        }


        switch (student1){
            case null:
                System.out.println("Object is null");
                break;
            case Student st:
                System.out.println(st.name());
                break;
            case Teacher tch:
                System.out.println(tch.lastName());
                break;
            default:
                System.out.println("default...");
        }
    }
}
