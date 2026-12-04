package th.ac.cdti.rottenpotatoes.domain;

import java.time.LocalDate;
import java.util.Objects;

public record Movie(
        String title,
        Rating rating,
        String description,
        LocalDate releaseDate) implements Comparable<Movie> {

    public Movie { // compact constructor
        Objects.requireNonNull(title, "title");
        Objects.requireNonNull(releaseDate, "releaseDate");

        title = title.strip();
        if (title.isBlank()) {
            throw new IllegalArgumentException("title must not be blank");
        }

        if (releaseDate.isBefore(LocalDate.of(1930, 1, 1))) {
            throw new IllegalArgumentException("releaseDate must be in 1930 or later");
        }

        if (!ReleasePolicy.isAllowed(releaseDate, rating)) {
            throw new IllegalArgumentException(
                    "rating is required for movies released on or after " + ReleasePolicy.MPAA_START);
        }

        description = (description == null) ? "" : description;
    }

    @Override
    public int compareTo(Movie other) {
        return title.compareToIgnoreCase(other.title);
    }
}