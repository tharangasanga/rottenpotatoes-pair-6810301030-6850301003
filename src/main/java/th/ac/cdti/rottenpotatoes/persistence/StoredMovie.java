package th.ac.cdti.rottenpotatoes.persistence;

import th.ac.cdti.rottenpotatoes.domain.Movie;

public record StoredMovie(long id, Movie movie) {}
