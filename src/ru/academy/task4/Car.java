package ru.academy.task4;

public class Car extends Hardware{
    public Car(){
        super("Машина");
    }

    @Override
    public void sound() {
        System.out.println("ВрррррррРРРРРРрррРРРРР");
    }

    @Override
    public void desc() {
        System.out.println("Ну утильсбор конский конечно,правда денег и раньше на тебя не было.");
    }
}
