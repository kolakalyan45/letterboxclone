package com.letterboxd.review.rating_service.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;


import com.letterboxd.review.rating_service.movies.MyComment;
import com.letterboxd.review.rating_service.movies.movieComment;
import com.letterboxd.review.rating_service.repos.MyCommentRepo;
import com.letterboxd.review.rating_service.repos.movieCommentsRepo;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("api/rera/moviecomment")
public class movieCommentController {

	MyCommentRepo myCommentRepo;
	
	movieCommentsRepo movieCommentsRepo;
	
	
	@PostMapping("addComment/{movieId}")
	private ResponseEntity<?> addComment(@PathVariable String movieId,@RequestBody MyComment comment){
	
		Optional<movieComment> existMovieComments = movieCommentsRepo.findByMovieId(movieId);
		movieComment exiComment;
		if(!existMovieComments.isEmpty()) {
			exiComment = existMovieComments.get();
		}else {
			movieComment moviecomment = new movieComment();
		   moviecomment.setMovieId(movieId);
			exiComment = movieCommentsRepo.save(moviecomment);
		}
		
		comment.setMovieComment(exiComment);
		
		myCommentRepo.save(comment);
		
		return ResponseEntity.ok(true);
	}
	
	
	@DeleteMapping("deletecomment/{movieId}/{commentid}")
	private ResponseEntity<?> deleteComment(@PathVariable String movieId, @PathVariable int commentid,HttpServletRequest http){

		int userId = (int) http.getAttribute("userId");
		List<MyComment> allcomments = myCommentRepo.findBymovieComment_movieIdAndAuthor(movieId, userId);
		Optional<MyComment> existcomments = myCommentRepo.findById(commentid);
		if (existcomments.isEmpty() || !allcomments.contains(existcomments)) {
		return ResponseEntity.badRequest().build();	
		}else {
			myCommentRepo.deleteById(commentid);
			return ResponseEntity.ok(true);
		}
	}
	
	
	@PostMapping("add-like-to-comment/{commentId}")
	private ResponseEntity<?> addLiketoComment(@PathVariable int commentId, HttpServletRequest http){
		int userId = (int) http.getAttribute("userId");
		Optional<MyComment> myOptional = myCommentRepo.findById(commentId);
		 MyComment myComment = myOptional.get();
		if(myOptional.isEmpty() || myComment.getAuthor() == userId)return ResponseEntity.badRequest().build();
		List<Integer> likedUsers =myComment.getLikedUsers();
		likedUsers.add(userId);
		myComment.setLikedUsers(likedUsers);
		myCommentRepo.save(myComment);
		
		return ResponseEntity.ok(true);
       
	}
	
	@DeleteMapping("un-like-to-comment/{commentId}")
	private ResponseEntity<?> unlikeLiketoComment(@PathVariable int commentId, HttpServletRequest http){
		int userId = (int) http.getAttribute("userId");
		Optional<MyComment> myOptional = myCommentRepo.findById(commentId);
		 MyComment myComment = myOptional.get();
		if(myOptional.isEmpty() || myComment.getAuthor() == userId || !myComment.getLikedUsers().contains(userId))return ResponseEntity.badRequest().build();
		List<Integer> likedUsers =myComment.getLikedUsers();
		likedUsers.remove(commentId);
		myComment.setLikedUsers(likedUsers);
		myCommentRepo.save(myComment);
		
		return ResponseEntity.ok(true);
       
	}
	
	
}
