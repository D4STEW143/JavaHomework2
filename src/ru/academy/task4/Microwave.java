package ru.academy.task4;

public class Microwave extends Hardware{
    public Microwave(){
        super("Микроволновка");
    }

    @Override
    public void sound() {
        System.out.println("ЗззЗЗззЗЗЗЗЗззЗззЗЗЗЗЗззЗз");
    }

    @Override
    public void desc() {
        System.out.println("Не заменима в областях нагревания тарелки вместо еды.");
    }
}
