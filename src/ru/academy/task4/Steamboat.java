package ru.academy.task4;

public class Steamboat extends Hardware{
    public Steamboat(){
        super("Пароход");
    }

    @Override
    public void sound() {
        System.out.println("ВУУУУУУУУУМ ВУУУУУУМ");
    }

    @Override
    public void desc() {
        System.out.println("Ну такое увидеть конечно уже редкость. Поэтому я и не видел");
    }
}
