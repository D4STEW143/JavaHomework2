package ru.academy.task5;

public class Ukulele extends Instrument{
    public Ukulele(){
        super("Укулеле");
    }

    @Override
    public void sound() {
        System.out.println("*Звук укулеле*");
    }

    @Override
    public void desc() {
        System.out.println("Укулеле — четырёхструнный щипковый музыкальный инструмент, разновидность гитары.");
    }

    @Override
    public void history() {
        System.out.println("Появилась на Гавайских островах во второй половине XIX века (привезена португальцами).\nНазвание «укулеле» (ʻukulele) переводится как «скачущая блоха» — отсылка к быстрым движениям правой руки при игре");
    }
}
