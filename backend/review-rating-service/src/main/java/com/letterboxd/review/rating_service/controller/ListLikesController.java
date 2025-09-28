package com.letterboxd.review.rating_service.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.letterboxd.review.rating_service.lists.ListLikes;
import com.letterboxd.review.rating_service.repos.LCommentsrepo;
import com.letterboxd.review.rating_service.repos.ListCommentsRepo;
import com.letterboxd.review.rating_service.repos.listLikesrepo;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("api/rera/listlike")
public class ListLikesController {

	
	
	public ListLikesController(listLikesrepo likesrepo) {
		super();
		this.likesrepo = likesrepo;
	}

	listLikesrepo likesrepo;
	
	@PostMapping("add-like-to-list/{listid}")
	private ResponseEntity<?> addliketolist(@PathVariable int listid ,HttpServletRequest http){
		int userId = (int) http.getAttribute("userId");
		
		Optional<ListLikes> listlike = likesrepo.findBylistId(listid);
		ListLikes existone;
		if(listlike.isEmpty()) {
			ListLikes newlist= new ListLikes();
			newlist.setListId(listid);
			existone = likesrepo.save(newlist);
		}else {
			existone = listlike.get();
		}
	
		List<Integer> likedusers= existone.getLikedUsers();
		if(likedusers.contains(userId)) {
			return ResponseEntity.badRequest().build();
		}else {
			likedusers.add(userId);
			existone.setLikedUsers(likedusers);
			likesrepo.save(existone);
			return ResponseEntity.ok(true);
		}
		
	}

	@PostMapping("add-like-to-list/{listid}")
	private ResponseEntity<?> UnliketoList(@PathVariable int listid ,HttpServletRequest http){
		int userId = (int) http.getAttribute("userId");
		
		Optional<ListLikes> listlike = likesrepo.findBylistId(listid);
		ListLikes existone = listlike.get();
		List<Integer> likedusers  = existone.getLikedUsers();
		
		if(!likedusers.contains(userId)) {
			return ResponseEntity.badRequest().build();
		}else likedusers.remove(userId);
		
		existone.setLikedUsers(likedusers);
		
		likesrepo.save(existone);
		return ResponseEntity.ok(true);
	}
	
	
	@GetMapping("get-liked-users/{listId}")
	private ResponseEntity<?> getLikedUsers(@PathVariable int listId){
		
		Optional<ListLikes> existdata = likesrepo.findBylistId(listId);
		if(existdata.isEmpty())return ResponseEntity.ok(false);
		List<Integer> likedusers  = existdata.get().getLikedUsers();
		
		return ResponseEntity.ok(likedusers);
	}
	
	@GetMapping("get-list-users/{userId}")
	private ResponseEntity<?> getListUsers(@PathVariable int userId){
		List<ListLikes> alllists  = likesrepo.findByLikedUsersContaining(userId);
		if(alllists.size() == 0)return ResponseEntity.ok(false);
		List<Integer> listsid = alllists.stream()
				.map(ListLikes::getListId)
				.toList();
		return ResponseEntity.ok(listsid);
	}
	



	
}
