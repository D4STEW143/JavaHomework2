package ru.academy.task1;

import java.util.Objects;

public class Pilot extends Human{
    private int yearsOfFlying;
    private String companyName;
    private  String rank;

    public Pilot(String firstName, String lastName, int age, int yearsOfFlying, String companyName, String rank) {
        super(firstName, lastName, age);
        this.yearsOfFlying = yearsOfFlying;
        this.companyName = companyName;
        this.rank = rank;
    }

    public void fly(){
        System.out.println("There are only stars above!");
    }

    public int getYearsOfFlying() {
        return yearsOfFlying;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getRank() {
        return rank;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Pilot pilot)) return false;
        if (!super.equals(object)) return false;
        return yearsOfFlying == pilot.yearsOfFlying && Objects.equals(companyName, pilot.companyName) && Objects.equals(rank, pilot.rank);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), yearsOfFlying, companyName, rank);
    }

    @Override
    public String toString() {
        return "%s, Стаж полетов: %s, Название авиакомпании: %s, Ранг: %s".formatted(super.toString(), yearsOfFlying, companyName, rank);
    }
}
