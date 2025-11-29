package ua.model;

import java.util.List;
import ua.model.Player;
import ua.enums.PlayerPosition;
import ua.model.Coach;

public record Team(String name, Coach coach, List<Player> players) {

    public int countForwards() {
        return (int) players.stream()
                .filter(p -> p.position() == PlayerPosition.FORWARD)
                .count();
    }
}
