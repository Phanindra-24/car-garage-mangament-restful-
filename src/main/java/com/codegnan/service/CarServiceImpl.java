package com.codegnan.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.codegnan.entity.Car;
import com.codegnan.repository.CarRepository;
@Service
public class CarServiceImpl implements CarService {
	
	private CarRepository carRepository;

	public CarServiceImpl(CarRepository carRepository) {
		super();
		this.carRepository = carRepository;
	}

	@Override
	public Car addCar(Car car) {
		return carRepository.save(car);
	}

	@Override
	public Car findByCarId(Integer id) {
		Optional<Car> optional=carRepository.findById(id);
		if(optional.isPresent()){
			return optional.get();
		} else {
			throw new RuntimeException("Car not Found in DB");
		}
	}

	@Override
	public Car updateCar(Integer id, Car car) {
		Car dbCar=findByCarId(id);
		dbCar.setOwnerName(car.getOwnerName());
		dbCar.setBrand(car.getBrand());
		dbCar.setModel(car.getModel());
		dbCar.setPrice(car.getPrice());
		carRepository.save(dbCar);
		return dbCar;
	}

	@Override
	public List<Car> findAllCars() {
		return carRepository.findAll();
	}

	@Override
	public void deleteCar(Integer id) {
		Car dbCar=findByCarId(id);
		carRepository.deleteById(id);
	}

}
