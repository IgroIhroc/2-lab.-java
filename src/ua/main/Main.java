package ua.main;

import ua.model.*;
import ua.enums.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Player p1 = new Player("Андрiй", 24, PlayerPosition.DEFENDER);
        Player p2 = new Player("Олег", 21, PlayerPosition.FORWARD);
        Player p3 = new Player("Iгор", 19, PlayerPosition.MIDFIELDER);

        Coach coach = new Coach("Микола Петрович", 45, CoachRole.HEAD_COACH);

        Team team = new Team("FC Dynamo", coach, List.of(p1, p2, p3));

        System.out.println("=== Команда ===");
        System.out.println("Назва: " + team.name());
        System.out.println("Тренер: " + team.coach().name());
        System.out.println("Роль тренера: " + team.coach().duty());

        System.out.println("\n=== Гравцi ===");
        for (Player p : team.players()) {
            System.out.println(p.name() + " — " + p.position());
            System.out.println("   Опис ролi: " + p.getRoleDescription());
        }

        System.out.println("\nКiлькiсть нападникiв: " + team.countForwards());

        System.out.println("\n=== Switch-case приклад ===");
        PlayerPosition pos = PlayerPosition.GOALKEEPER;

        switch (pos) {
            case GOALKEEPER -> System.out.println("Обраний воротар.");
            case DEFENDER -> System.out.println("Обраний захисник.");
            case MIDFIELDER -> System.out.println("Обраний пiвзахисник.");
            case FORWARD -> System.out.println("Обраний нападник.");
        }
    }
}
