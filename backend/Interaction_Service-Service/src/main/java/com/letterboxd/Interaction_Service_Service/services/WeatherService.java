package com.letterboxd.Interaction_Service_Service.services;

import java.util.Optional;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class WeatherService implements WeatherDao{
	
	weatherrepo weatherrepo;

	
	public WeatherService(com.letterboxd.Interaction_Service_Service.services.weatherrepo weatherrepo) {
		super();
		this.weatherrepo = weatherrepo;
	}

	@Override
	public Report saveReport(Report report) {
	
	try {
		return weatherrepo.save(report);
	} catch (Exception e) {
		  throw new RuntimeException("Failed to save report: " + e.getMessage(), e);
		  }
	}

	@Override
	public Report getbyId(int id) {
	
		return weatherrepo.findById(id).get();
	}

	@Override
	@Cacheable(value = "weather",key = "#name")
	public Report fetchByName(String name) {
		System.err.println("fetch by name is excuted");
			Optional<Report> op = weatherrepo.findBycityName(name);
			
		  if(!op.isEmpty())return op.get();
		  else throw new RuntimeException("something went wrong");
	
	}

	@Override
	@CachePut(value = "weather",key = "#report.cityName")
	public Report update(Report report, int id) {
		Optional<Report> exist  = weatherrepo.findById(id);
		Report existReport = exist.get();
		
		existReport.setTemp(report.getTemp());
		existReport.setCityName(report.getCityName());
		
		return weatherrepo.save(existReport);
	}

	@Override
	@CacheEvict(value = "weather",key = "#city")
	public void deletebyId(String city) {
		
		weatherrepo.deleteBycityName(city);		
	}

}
