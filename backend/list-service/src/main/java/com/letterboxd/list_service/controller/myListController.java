package com.letterboxd.list_service.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.aspectj.weaver.tools.Trace;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.letterboxd.list_service.models.MyList;
import com.letterboxd.list_service.repo.myListRepo;

@RestController
@RequestMapping("api/list")
public class myListController {

	myListRepo myListRepo;
	
		
	public myListController(com.letterboxd.list_service.repo.myListRepo myListRepo) {
		super();
		this.myListRepo = myListRepo;
	}



	@PostMapping("/create")
	public ResponseEntity<?> createmyList(@RequestBody MyList myList){
		
		myListRepo.save(myList);
		
	return  ResponseEntity.ok("sucess");
	}

	@PutMapping("/update/{id}")
    public ResponseEntity<?> updateList(@RequestBody MyList myList,@PathVariable int id){
		System.out.println(id);
		Optional<MyList> existList = myListRepo.findById(id);
		if(!existList.isPresent())return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Something went wrong");
	   MyList currentList = existList.get();
	   currentList.setCreatedAt(String.valueOf(LocalDate.now()));
	   currentList.setDescription(myList.getDescription());
	   currentList.setMoviesId(myList.getMoviesId());
	   currentList.setStatus(myList.isStatus());
	   currentList.setTitle(myList.getTitle());
	   myListRepo.save(currentList);
	   
	   return ResponseEntity.ok("Update successful");

	   
    }

	@GetMapping("getlist/{id}")
	public ResponseEntity<?> getbyFullList(@PathVariable int id){
		Optional<MyList> exist = myListRepo.findById(id);
		
		if(!exist.isPresent())return ResponseEntity.badRequest().body("list not found");
		return ResponseEntity.ok(exist.get());
	}
	@GetMapping("/get")
	public ResponseEntity<?> getBySearch(@RequestParam String query) {
	    List<MyList> exist = myListRepo.findByTitleContainingIgnoreCase(query);
	    if (exist.isEmpty()) return ResponseEntity.badRequest().build();
	    return ResponseEntity.ok(exist);  // Will return JSON if MyList is serializable
	}

}
