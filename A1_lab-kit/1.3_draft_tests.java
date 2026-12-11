
  @Test
  void findByRatingReturnsMoviesWithThatRating() {
    List<Movie> result = catalog.findByRating(Rating.R);

    assertThat(result).hasSize(2);
    assertThat(result)
        .extracting(Movie::title)
        .containsExactly("The Terminator", "When Harry Met Sally");
  }

  @Test
  void findByRatingWithNullReturnsAllMovies() {
    List<Movie> result = catalog.findByRating(null);

    assertThat(result).hasSize(5);
  }
