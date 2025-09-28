package com.letterbooxclone.profile_service.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.letterbooxclone.profile_service.models.PersonalDetails;

	@Repository
	public interface personalRepo extends JpaRepository<PersonalDetails, Integer> {
	
		PersonalDetails findByuserId(int id);
		
	}
