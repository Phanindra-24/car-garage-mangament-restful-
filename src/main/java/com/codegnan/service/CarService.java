package com.codegnan.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.codegnan.entity.Car;
@Service
public interface CarService {

	public Car addCar(Car car);
	public Car findByCarId(Integer id);
	public Car updateCar(Integer id,Car car);
	public List<Car>findAllCars();
	public void deleteCar(Integer id);
}
