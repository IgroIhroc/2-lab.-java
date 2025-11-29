package ua.model;

import ua.enums.PlayerPosition;

public record Player(String name, int age, PlayerPosition position) {

    public String getRoleDescription() {
        return switch (position) {
            case GOALKEEPER -> "Грає у воротах та вiдповiдає за захист";
            case DEFENDER -> "Основний захисник команди";
            case MIDFIELDER -> "Контролює центр поля та роздає передачi";
            case FORWARD -> "Атакувальний гравець, забиває голи";
        };
    }
}
