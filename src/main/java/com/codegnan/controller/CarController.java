package com.codegnan.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.entity.Car;
import com.codegnan.service.CarService;

@RestController
public class CarController {
private CarService carService;

private static final Logger log=LoggerFactory.getLogger(CarController.class);

public CarController(CarService carService) {
	super();
	this.carService = carService;
	}
@PostMapping("/api/cars")
@ResponseStatus(code=HttpStatus.CREATED)//201
public Car createCar(@RequestBody Car car) {
	log.info("CarController::createCar{}",car.getId());
	return carService.addCar(car);
	}
@GetMapping("/api/cars/{id}")
public Car fetchCar(@PathVariable Integer id) {
	log.info("CarController::fetchCar for{}",id);
	return carService.findByCarId(id);
	}
@GetMapping("/api/cars")
public List<Car> findAllCars(){
	log.info("CarController::fetch all cars");
	return carService.findAllCars();
	}
@PutMapping("/api/cars/{id}")
public Car update(@PathVariable Integer id,@RequestBody Car car) {
	log.info("CarController::update all cars",car.getId());
	return carService.updateCar(id, car);
	}
@DeleteMapping("/api/cars/{id}")
@ResponseStatus(code=HttpStatus.NO_CONTENT)
public void delete(@PathVariable Integer id) {
	log.info("CarController::delete for{}",id);
	carService.deleteCar(id);
}
}
