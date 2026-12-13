package com.javacourse.project.hibernateAndJpa2.business;

import java.util.List;

import com.javacourse.project.hibernateAndJpa2.entities.City;

public interface ICityService {
	
	List<City> getAll();
	void add(City city);
	void update(City city);
	void delete (City city);
	City getById(int id);
	

}
