package com.letterboxd.review.rating_service.repos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.letterboxd.review.rating_service.movies.movieComment;

public interface movieCommentsRepo extends JpaRepository<movieComment, Integer> {

	Optional<movieComment> findByMovieId(String movieId);
}
