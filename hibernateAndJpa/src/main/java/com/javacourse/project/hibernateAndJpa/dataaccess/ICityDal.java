package com.javacourse.project.hibernateAndJpa.dataaccess;

import java.util.List;

import com.javacourse.project.hibernateAndJpa.entities.City;

public interface ICityDal {

	List<City> getAll();

	void add(City city);

	void update(City city);

	void delete(City city);

}
