package ru.academy.task1;

import java.util.Objects;

public class Builder extends Human{
    private int yearsOfBuilding;
    public Builder(String firstName, String lastName, int age, int yearsOfBuilding){
        super(firstName, lastName, age);
        this.yearsOfBuilding = yearsOfBuilding;
    }
    public void build(){
        System.out.println("Building.......Done!");
    }

    public int getYearsOfBuilding() {
        return yearsOfBuilding;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Builder builder)) return false;
        if (!super.equals(object)) return false;
        return yearsOfBuilding == builder.yearsOfBuilding;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), yearsOfBuilding);
    }

    @Override
    public String toString() {
        return "%s, Стаж в строительстве: %s".formatted(super.toString(), yearsOfBuilding);
    }
}
