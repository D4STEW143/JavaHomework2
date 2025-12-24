package ru.academy.task3;

import java.util.Objects;

public class Money {
    private String currencyName;
    private int integerPart;
    private int fractionalPart;

    public Money(String currencyName){
        this.currencyName = currencyName;
        this.integerPart = 0;
        this.fractionalPart = 0;
    }

    public double show(){
        return Double.parseDouble("%s.%s".formatted(integerPart, fractionalPart));
    }

    protected void setIntegerPart(int integerPart) {
        this.integerPart = integerPart;
    }

    protected void setFractionalPart(int fractionalPart) {
        this.fractionalPart = fractionalPart;
    }

    public String getCurrencyName() {
        return currencyName;
    }

    public int getIntegerPart() {
        return integerPart;
    }

    public int getFractionalPart() {
        return fractionalPart;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Money money)) return false;
        return integerPart == money.integerPart && fractionalPart == money.fractionalPart && Objects.equals(currencyName, money.currencyName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(currencyName, integerPart, fractionalPart);
    }

    @Override
    public String toString() {
        return "%s.%s, выбранная валюта: %s".formatted(integerPart, fractionalPart, currencyName);
    }
}
