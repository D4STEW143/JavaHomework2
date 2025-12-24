package ru.academy.task5;

public class Violin extends Instrument{
    public Violin(){
        super("Скрипка");
    }

    @Override
    public void sound() {
        System.out.println("*Звук скрипки*");
    }

    @Override
    public void desc() {
        System.out.println("Скрипка — струнный смычковый музыкальный инструмент высокого регистра.");
    }

    @Override
    public void history() {
        System.out.println("Скрипка — ведущий инструмент в симфоническом и камерном оркестре, основа скрипичного семейства (наряду с альтом, виолончелью и контрабасом).\nСовременный вид приобрела в XVI веке, расцвет пришёлся на XVI–XVIII века.");
    }

}
