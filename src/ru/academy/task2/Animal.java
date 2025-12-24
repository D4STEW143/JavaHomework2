package ru.academy.task2;

import java.util.Objects;

public class Animal {
    private String name;
    private String family;
    private String skinType;
    private String habitatArea;

    public Animal(String name, String family, String skinType, String habitatArea){
        this.name = name;
        this.family = family;
        this.skinType = skinType;
        this.habitatArea = habitatArea;
    }

    public String getName() {
        return name;
    }

    public String getFamily() {
        return family;
    }

    public String getSkinType() {
        return skinType;
    }

    public String getHabitatArea() {
        return habitatArea;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Animal animal)) return false;
        return Objects.equals(name, animal.name) && Objects.equals(family, animal.family) && Objects.equals(skinType, animal.skinType) && Objects.equals(habitatArea, animal.habitatArea);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, family, skinType, habitatArea);
    }

    @Override
    public String toString() {
        return "Название: %s, семейство: %s, тип кожного покрова: %s, ареал обитания: %s".formatted(name, family, skinType, habitatArea);
    }
}
