package org.douglas.model;

public enum DifficultyLevel {
    NIVEL_1(1, "Muito Fácil"),
    NIVEL_2(2, "Fácil"),
    NIVEL_3(3, "Médio"),
    NIVEL_4(4, "Difícil"),
    NIVEL_5(5, "Muito Difícil");

    private final int level;
    private final String description;

    DifficultyLevel(int level, String description) {
        this.level = level;
        this.description = description;
    }

    public int getLevel() {
        return level;
    }

    public String getDescription() {
        return description;
    }

    public DifficultyLevel decrease() {
        return switch (this) {
            case NIVEL_5 -> NIVEL_4;
            case NIVEL_4 -> NIVEL_3;
            case NIVEL_3 -> NIVEL_2;
            case NIVEL_2, NIVEL_1 -> NIVEL_1; // Já está no mínimo
        };
    }

    public DifficultyLevel increase() {
        return switch (this) {
            case NIVEL_1 -> NIVEL_2;
            case NIVEL_2 -> NIVEL_3;
            case NIVEL_3 -> NIVEL_4;
            case NIVEL_4, NIVEL_5 -> NIVEL_5; // Já está no máximo
        };
    }

    public static DifficultyLevel fromLevel(int level) {
        return switch (level) {
            case 1 -> NIVEL_1;
            case 2 -> NIVEL_2;
            case 3 -> NIVEL_3;
            case 4 -> NIVEL_4;
            case 5 -> NIVEL_5;
            default -> NIVEL_5; // Default é o mais difícil
        };
    }

    public static DifficultyLevel getDefault() {
        return NIVEL_5; // Todas as questões começam no nível 5
    }

    @Override
    public String toString() {
        return "Nível " + level + " - " + description;
    }
}
