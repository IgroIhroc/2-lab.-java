package ua.model;

import ua.enums.CoachRole;

public record Coach(String name, int age, CoachRole role) {

    public String duty() {
        return switch (role) {
            case HEAD_COACH -> "Головний тренер i керує командою.";
            case ASSISTANT_COACH -> "Асистент i допомагає головному тренеру.";
            case FITNESS_COACH -> "Тренер з фiзпiдготовки.";
            case GOALKEEPING_COACH -> "Тренер воротарiв.";
        };
    }
}
