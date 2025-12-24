package ru.academy.task5;

public class Trombone extends Instrument{
    public Trombone(){
        super("Тромбон");
    }

    @Override
    public void sound() {
        System.out.println("*Звук тромбона*");
    }

    @Override
    public void desc() {
        System.out.println("Тромбон — медный духовой амбушюрный инструмент басово‑тенорового регистра.");
    }

    @Override
    public void history() {
        System.out.println("Появился в XV веке (предшественник — сакбут).\nСовременный вид приобрёл в середине XIX века (важное нововведение — квартвентиль, 1839г.)\nСтал постоянным членом оркестра на рубеже XVIII–XIX веков.");
    }
}
