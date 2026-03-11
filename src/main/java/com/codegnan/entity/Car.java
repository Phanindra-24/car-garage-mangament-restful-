package com.codegnan.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Car {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
private int id;
private String ownerName;
private String brand;
private String model;
private String price;

public Car(String ownerName, String brand, String model, String price) {
	super();
	this.ownerName = ownerName;
	this.brand = brand;
	this.model = model;
	this.price = price;
	}
}
