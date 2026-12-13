package com.javacourse.project.hibernateAndJpa2.dataaccess;
import java.util.List;

import com.javacourse.project.hibernateAndJpa2.entities.City;


public interface ICityDal {
	
	List<City> getAll();
	void add(City city);
	void update(City city);
	void delete (City city);
	City getByID(int id);	
	
	

}
