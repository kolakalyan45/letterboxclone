package com.letterboxd.review.rating_service.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.letterboxd.review.rating_service.lists.LComment;

public interface LCommentsrepo extends JpaRepository<LComment, Integer> {

}
