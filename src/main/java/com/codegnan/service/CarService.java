package com.codegnan.service;

	import java.util.List;
	import com.codegnan.dto.Car;

	public interface CarService {
	    String addCar(Car c);
	    Car getCarById(int id);
	    List<Car> getAllCar();
	    String updateCar(Car c);
	    String deleteCar(int id);
	}

