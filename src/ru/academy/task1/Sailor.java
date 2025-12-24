package ru.academy.task1;

import java.util.Objects;

public class Sailor extends Human{
    int yearsOfSailing;

    public Sailor(String firstName, String lastName, int age, int yearsOfSailing) {
        super(firstName, lastName, age);
        this.yearsOfSailing = yearsOfSailing;
    }

    public void sail(){
        System.out.println("Going over the horizon!");
    }

    public int getYearsOfSailing() {
        return yearsOfSailing;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Sailor sailor)) return false;
        if (!super.equals(object)) return false;
        return yearsOfSailing == sailor.yearsOfSailing;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), yearsOfSailing);
    }

    @Override
    public String toString() {
        return "%s, Сколько лет в море: %s".formatted(super.toString(), yearsOfSailing);
    }
}
