package com.letterboxd.authentication_service.repos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.letterboxd.authentication_service.models.myUser;

public interface myUserRepo extends JpaRepository<myUser, Integer> {
	
	Optional<myUser> findByemail(String email);
    boolean existsByemail(String email);
    boolean existsByuserName(String name);
    Optional<myUser> findByuserName(String email);
}
