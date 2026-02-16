package com.codegnan.service;

	import java.util.List;
	import com.codegnan.dao.*;
	import com.codegnan.dto.Car;

	public class CarServiceImpl implements CarService {

	    CarDao dao = new CarDaoImpl();

		@Override
		public String addCar(Car c) {
			return dao.save(c);
		}

		@Override
		public Car getCarById(int id) {
			return dao.findById(id);
		}

		@Override
		public List<Car> getAllCar() {
			return dao.findAll();
		}

		@Override
		public String updateCar(Car c) {
			return dao.update(c);
		}

		@Override
		public String deleteCar(int id) {
			return dao.deleteById(id);
		}

	    

	}