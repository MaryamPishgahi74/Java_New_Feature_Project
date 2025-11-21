package org.example.java17.sealed;

public  sealed class Car extends Vehicle permits BMW {

    public void drive(){
        System.out.println("Car driving");
    }
}
