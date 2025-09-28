package com.letterboxd.review.rating_service.repos;

import org.springframework.data.domain.Pageable; // ✅ Correct Pageable

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;

import com.letterboxd.review.rating_service.movies.movieWatched;

public interface moviewWatchedRepo extends JpaRepository<movieWatched, Integer> {

	Page<movieWatched> findByuserId(int userId,Pageable pagable);
	Optional<movieWatched> findByuserId(int userId);
	
}
