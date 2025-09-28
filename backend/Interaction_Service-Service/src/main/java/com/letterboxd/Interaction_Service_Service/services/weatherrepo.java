package com.letterboxd.Interaction_Service_Service.services;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface weatherrepo extends JpaRepository<Report, Integer> {

	Optional<Report> findBycityName(String name);
	void deleteBycityName(String name);
}
