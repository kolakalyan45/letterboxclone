package com.letterboxd.review.rating_service.controller;

import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.letterboxd.review.rating_service.lists.LComment;
import com.letterboxd.review.rating_service.lists.ListComments;
import com.letterboxd.review.rating_service.repos.LCommentsrepo;
import com.letterboxd.review.rating_service.repos.ListCommentsRepo;

public class ListCommentController {
	
     LCommentsrepo lCommentsrepo;
	
	ListCommentsRepo listCommentsRepo;
	
	@PostMapping("add-comment-list/{listId}")
	private ResponseEntity<?> addComment(@RequestBody LComment lcomment,@PathVariable int  listId){
		
		
		Optional<ListComments> optional= listCommentsRepo.findBylistId(listId);
		ListComments existListComments;
		if(optional.isEmpty()) {
			ListComments listComments = new ListComments();
			listComments.setListId(listId);
			existListComments = listCommentsRepo.save(listComments);
		}else existListComments = optional.get();
		
		lcomment.setListComments(existListComments);
		
		lCommentsrepo.save(lcomment);
		return ResponseEntity.ok(true);
		}
	

	@DeleteMapping("delete-comment-list/{listId}/{commentid}")
	private ResponseEntity<?> deleteComment(@PathVariable int commentid,@PathVariable int  listId){
		if(!lCommentsrepo.existsById(commentid))return ResponseEntity.ok(false);
            		
	    lCommentsrepo.deleteById(commentid);	

		
		return ResponseEntity.ok(true);
		}
	

}
