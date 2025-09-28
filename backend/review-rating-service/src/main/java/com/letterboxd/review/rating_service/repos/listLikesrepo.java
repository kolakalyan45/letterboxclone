package com.letterboxd.review.rating_service.repos;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.letterboxd.review.rating_service.lists.ListLikes;

public interface listLikesrepo extends JpaRepository<ListLikes, Integer>{

	Optional<ListLikes> findBylistId(int id);
	List<ListLikes> findByLikedUsersContaining(int userId);
	
}
