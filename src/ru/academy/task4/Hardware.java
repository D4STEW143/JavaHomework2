package ru.academy.task4;

import java.util.Objects;

public abstract class Hardware {
    private String name;

    protected Hardware(String name){
        this.name = name;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Hardware hardware)) return false;
        return Objects.equals(name, hardware.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    @Override
    public String toString() {
        return "Можно было вызвать show()";
    }

    public void show(){
        System.out.println("Название: %s".formatted(this.name));
    }
    public abstract void sound();
    public abstract void desc();
}
