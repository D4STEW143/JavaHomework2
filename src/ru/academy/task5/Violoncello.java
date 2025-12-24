package ru.academy.task5;

public class Violoncello extends Instrument{
    public Violoncello(){
        super("Виолончель");
    }

    @Override
    public void sound() {
        System.out.println("*Звук виолончели*");
    }

    @Override
    public void desc() {
        System.out.println("Виолончель — струнный смычковый музыкальный инструмент скрипичного семейства басово‑тенорового регистра.");
    }

    @Override
    public void history() {
        System.out.println("Появилась в начале XVI века (предшественник — виола да гамба).\nКлассическая модель сформировалась в XVII–XVIII веках благодаря итальянским мастерам.\nК середине XVIII века утвердилась как концертный инструмент, вытеснив виолу да гамбу.\nОкончательное признание как ведущего инструмента — в XX веке.");
    }
}
