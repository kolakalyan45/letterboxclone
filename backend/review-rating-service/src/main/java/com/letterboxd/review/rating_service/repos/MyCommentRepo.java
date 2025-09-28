package com.letterboxd.review.rating_service.repos;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.letterboxd.review.rating_service.movies.MyComment;

public interface MyCommentRepo extends JpaRepository<MyComment, Integer>{

	List<MyComment> findBymovieComment_movieIdAndAuthor(String movieId,int userId);
	
}
