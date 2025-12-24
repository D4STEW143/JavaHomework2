package ru.academy;

import ru.academy.task1.*;
import ru.academy.task2.*;
import ru.academy.task3.*;
import ru.academy.task4.*;
import ru.academy.task5.*;


public class Main {
    static void main(String[] args){
        boolean task1 = false, task2 = false, task3 = false, task4 = false, task5 = true;
        if(task1){
        Builder bob = new Builder("Bob", "Builder", 45, 20);
        System.out.println(bob.toString());
        bob.build();

        Sailor dick = new Sailor("Dick", "Sailor", 51, 29);
        System.out.println(dick.toString());
        dick.sail();

        Pilot sam = new Pilot("Sam", "Pilot", 29, 4, "S7", "Second pilot");
        System.out.println(sam.toString());
        sam.fly();
        }
        if(task2){
            Animal tiger = new Tiger();
            System.out.println(tiger.toString());
            Animal crocodile = new Crocodile();
            System.out.println(crocodile.toString());
            Animal kangaroo = new Kangaroo();
            System.out.println(kangaroo.toString());
        }
        if(task3){
            Money dollar = new Money("dollar");
            System.out.println(dollar.show());

            Product pc = new Product("Компьютер", "электроника", "рубль", 75000, 89);
            System.out.println(pc.toString());
            System.out.println(pc.reducePrice(30000.19));
        }
        if(task4){
            Hardware kettle = new Kettle();
            kettle.show();
            kettle.sound();
            kettle.desc();
            Hardware microwave = new Microwave();
            microwave.show();
            microwave.sound();
            microwave.desc();
            Hardware car = new Car();
            car.show();
            car.sound();
            car.desc();
            Hardware steamboat = new Steamboat();
            steamboat.show();
            steamboat.sound();
            steamboat.desc();
        }
        if(task5){
            Instrument viola = new Violin();
            viola.show();
            viola.sound();
            viola.desc();
            viola.history();
            Instrument vialnch = new Violoncello();
            vialnch.show();
            vialnch.sound();
            vialnch.desc();
            vialnch.history();
            Instrument ukulele = new Ukulele();
            ukulele.show();
            ukulele.sound();
            ukulele.desc();
            ukulele.history();
            Instrument trombone = new Trombone();
            trombone.show();
            trombone.sound();
            trombone.desc();
            trombone.history();
        }
    }
}
