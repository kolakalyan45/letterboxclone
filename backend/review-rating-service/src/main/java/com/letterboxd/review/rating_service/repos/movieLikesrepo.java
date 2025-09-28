package com.letterboxd.review.rating_service.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.letterboxd.review.rating_service.movies.movieLikes;

public interface movieLikesrepo extends JpaRepository<movieLikes, Integer> {

	 boolean existsByMovieIdAndUserId(String movieId, int userId);
	 void deleteByMovieIdAndUserId(String movieId, int userId);
	 List<movieLikes> findByMovieId(String movieId);
	 List<movieLikes> findByUserId(int userId);
	 
}
