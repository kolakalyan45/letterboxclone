package com.letterboxd.Interaction_Service_Service.services;

import org.springframework.stereotype.Service;

@Service
public interface WeatherDao {
	
	
	Report saveReport(Report report);
	
	Report getbyId(int id);
	
	Report fetchByName(String name);
	
	Report update(Report report,int id);
	
	void deletebyId(String name);

}
