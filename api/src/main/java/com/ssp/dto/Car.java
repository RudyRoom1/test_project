package com.ssp.dto;

import java.util.Objects;

public class Car extends Vehicle {
  private int seats;
  private String fuelType;

  public Car(String brand, String type, int seats, String fuelType) {
    super(brand, type);
    this.seats = seats;
    this.fuelType = fuelType;
  }

  @Override
  public boolean equals(Object object) {
    if (!super.equals(object)) return false;
    if (getClass() != object.getClass()) return false;

    Car car = (Car) object;
    return Objects.equals(this.seats, car.seats) && Objects.equals(this.fuelType, car.fuelType);
  }

  @Override
  public String toString() {
    return super.toString() + ",Car[seats -> " + seats + "fuelType => " + fuelType + "]";
  }

  @Override
  public int hashCode() {
    return Objects.hash(super.hashCode(), seats, fuelType);
  }
}
