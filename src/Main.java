import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Cinema cinema = new Cinema();

        // 6 корректных фильмов
        cinema.add(new Movie("M001", "Начало",          "фантастика", 148, 12));
        cinema.add(new Movie("M002", "Интерстеллар",    "фантастика", 169, 12));
        cinema.add(new Movie("M003", "Матрица",         "фантастика", 136, 16));
        cinema.add(new Movie("M004", "Король Лев",      "мультфильм",  88,  0));
        cinema.add(new Movie("M005", "Один дома",       "комедия",    103,  6));
        cinema.add(new Movie("M006", "Терминатор",      "боевик",     107, 18));

        System.out.println("=== getAll() ===");
        for (Movie m : cinema.getAll()) {
            System.out.println(m);
        }

        System.out.println("\n=== findByCode(\"M002\") ===");
        System.out.println(cinema.findByCode("M002").orElse(null));

        System.out.println("\n=== remove(\"M006\") ===");
        System.out.println("Удалён: " + cinema.remove("M006"));
        System.out.println("Повторный remove: " + cinema.remove("M006"));

        System.out.println("\n=== titlesShorterThan(\"фантастика\", 150) ===");
        System.out.println(cinema.titlesShorterThan("фантастика", 150));

        System.out.println("\n=== groupByAgeLimit() ===");
        Map<Integer, List<Movie>> grouped = cinema.groupByAgeLimit();
        grouped.forEach((age, list) ->
                System.out.println("Возраст " + age + "+: " + list.size() + " фильм(ов)"));

        // Ошибочная ситуация 1: некорректные данные в конструкторе
        System.out.println("\n=== Ошибка: пустое название ===");
        try {
            new Movie("M007", "", "драма", 100, 12);
        } catch (IllegalArgumentException e) {
            System.out.println("Перехвачено: " + e.getMessage());
        }

        System.out.println("\n=== Ошибка: длительность <= 0 ===");
        try {
            new Movie("M008", "Фильм", "драма", -5, 12);
        } catch (IllegalArgumentException e) {
            System.out.println("Перехвачено: " + e.getMessage());
        }

        // Ошибочная ситуация 2: добавление дубликата по code
        System.out.println("\n=== Ошибка: дубликат кода M001 ===");
        try {
            cinema.add(new Movie("M001", "Дубликат", "драма", 90, 0));
        } catch (IllegalArgumentException e) {
            System.out.println("Перехвачено: " + e.getMessage());
        }
    }
}