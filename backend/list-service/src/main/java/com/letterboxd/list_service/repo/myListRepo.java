package com.letterboxd.list_service.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.letterboxd.list_service.models.MyList;

@Repository
public interface myListRepo extends JpaRepository<MyList, Integer>{

	List<MyList> findByTitleContainingIgnoreCase(String keyword);
	
}
