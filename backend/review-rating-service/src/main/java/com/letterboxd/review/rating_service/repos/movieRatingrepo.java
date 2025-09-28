package com.letterboxd.review.rating_service.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.letterboxd.review.rating_service.movies.MovieRating;

public interface movieRatingrepo extends JpaRepository<MovieRating, Integer> {

	boolean existsByUserIdAndMovieId(int userId, String movieId);
	MovieRating findByUserIdAndMovieId(int userId, String movieId);

}
