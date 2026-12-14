import java.util.Objects;

public class Movie {
    private final String code;
    private final String title;
    private final String genre;
    private final int durationMin;
    private final int ageLimit;

    public Movie(String code, String title, String genre, int durationMin, int ageLimit) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Код фильма не должен быть пустой строкой");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Название фильма не должно быть пустой строкой");
        }
        if (genre == null || genre.isBlank()) {
            throw new IllegalArgumentException("Жанр фильма не должен быть пустой строкой");
        }
        if (durationMin <= 0) {
            throw new IllegalArgumentException(
                    "Длительность должна быть больше 0, получено: " + durationMin);
        }
        if (ageLimit < 0 || ageLimit > 18) {
            throw new IllegalArgumentException(
                    "Возрастное ограничение должно быть от 0 до 18, получено: " + ageLimit);
        }

        this.code = code;
        this.title = title;
        this.genre = genre;
        this.durationMin = durationMin;
        this.ageLimit = ageLimit;
    }

    public String getCode()      { return code; }
    public String getTitle()     { return title; }
    public String getGenre()     { return genre; }
    public int getDurationMin()  { return durationMin; }
    public int getAgeLimit()     { return ageLimit; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Movie)) return false;
        Movie movie = (Movie) o;
        return Objects.equals(code, movie.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }

    @Override
    public String toString() {
        return "Movie{code='" + code + "', title='" + title + "', genre='" + genre
                + "', durationMin=" + durationMin + ", ageLimit=" + ageLimit + "}";
    }
}
