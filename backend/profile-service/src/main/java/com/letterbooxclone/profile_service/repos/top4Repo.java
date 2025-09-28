package com.letterbooxclone.profile_service.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.letterbooxclone.profile_service.models.Top4movies;

@Repository
public interface top4Repo extends JpaRepository<Top4movies, Integer> {
	
	Top4movies findByUserId(int id);

}
