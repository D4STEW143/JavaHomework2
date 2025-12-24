package ru.academy.task1;

import java.util.Objects;

public class Human {
    private String firstName;
    private String lastName;
    private int age;

    public Human(String firstName, String lastName, int age){
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Имя: %s, Фамилия: %s, Возраст: %s".formatted(firstName, lastName, age);
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Human human)) return false;
        return age == human.age && Objects.equals(firstName, human.firstName) && Objects.equals(lastName, human.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, age);
    }
}
