package ru.academy.task4;

public class Kettle extends Hardware{
    public Kettle(){
        super("Чайник");
    }
    public void sound(){
        System.out.println("ШшшшшшшшшшШШШШШшШШшшшШШшшшШШшшшШШШшшшШШшШшш");
    }
    public void desc(){
        System.out.println("Как еще можно описать чайник, кроме как лучше помощника на кухне.");
    }

}
