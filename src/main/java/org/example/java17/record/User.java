package org.example.java17.record;

import java.util.Date;
import java.util.Objects;

public class User {
    private String name;
    private Date birthDate;
    private String lastName;
    //private int age;

    public User(String name, Date birthDate, String lastName) {
        this.name = name;
        this.birthDate = birthDate;
        this.lastName = lastName;
    }

    public String getName() {
        return name;
    }

   /* public void setName(String name) {
        this.name = name;
    }*/

    public Date getBirthDate() {
        return birthDate;
    }

  /*  public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }*/

    public String getLastName() {
        return lastName;
    }

  /*  public void setLastName(String lastName) {
        this.lastName = lastName;
    }*/

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(name, user.name) && Objects.equals(birthDate, user.birthDate) && Objects.equals(lastName, user.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, birthDate, lastName);
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", birthDate=" + birthDate +
                ", lastName='" + lastName + '\'' +
                '}';
    }
}
