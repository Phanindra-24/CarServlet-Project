package com.codegnan.dao;

import java.util.List;
import com.codegnan.dto.Car;

public interface CarDao {
    String save(Car car);
    Car findById(int id);
    List<Car> findAll();
    String update(Car car);
    String deleteById(int id);
}