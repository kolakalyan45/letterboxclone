package com.letterboxd.review.rating_service.repos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.letterboxd.review.rating_service.lists.ListComments;

public interface ListCommentsRepo extends JpaRepository<ListComments, Integer> {

	Optional<ListComments> findBylistId(int listId);
}
