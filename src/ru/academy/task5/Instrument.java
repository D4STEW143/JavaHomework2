package ru.academy.task5;

import java.util.Objects;

public abstract class Instrument {
    private final String name;

    protected Instrument(String name){
        this.name = name;
    }

    public void show(){
        System.out.println("Название: %s".formatted(this.name));
    }
    public abstract void sound();
    public abstract void desc();
    public abstract void history();

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Instrument that)) return false;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    @Override
    public String toString() {
        return "Используй show()";
    }
}
