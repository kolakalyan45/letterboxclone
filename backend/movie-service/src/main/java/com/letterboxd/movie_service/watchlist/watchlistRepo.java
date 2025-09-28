package com.letterboxd.movie_service.watchlist;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface watchlistRepo extends JpaRepository<WatchList, Integer> {

	List<WatchList> findByuserId(int userid);
	
}
