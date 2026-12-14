import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Cinema {
    private final Map<String, Movie> movies = new HashMap<>();

    public void add(Movie x) {
        if (x == null) {
            throw new IllegalArgumentException("Фильм не может быть null");
        }
        if (movies.containsKey(x.getCode())) {
            throw new IllegalArgumentException(
                    "Фильм с кодом '" + x.getCode() + "' уже существует");
        }
        movies.put(x.getCode(), x);
    }

    public Optional<Movie> findByCode(String code) {
        return Optional.ofNullable(movies.get(code));
    }

    public boolean remove(String code) {
        return movies.remove(code) != null;
    }

    public List<Movie> getAll() {
        // Новая копия: изменение возвращённого списка не влияет на хранилище
        return new ArrayList<>(movies.values());
    }

    public List<String> titlesShorterThan(String genre, int maxMinutes) {
        return movies.values().stream()
                .filter(m -> m.getGenre().equals(genre))
                .filter(m -> m.getDurationMin() < maxMinutes)
                .sorted(Comparator.comparingInt(Movie::getDurationMin))
                .map(Movie::getTitle)
                .collect(Collectors.toList());
    }

    public Map<Integer, List<Movie>> groupByAgeLimit() {
        return movies.values().stream()
                .collect(Collectors.groupingBy(Movie::getAgeLimit));
    }
}