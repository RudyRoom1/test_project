package com.ssp.dto;

import java.util.Objects;

public class Vehicle {
  private String brand;
  private String type;

  public Vehicle(String brand, String type) {
    this.brand = brand;
    this.type = type;
  }

  @Override
  public boolean equals(Object object) {
    if (this == object) return true;
    if (object == null || getClass() != object.getClass()) return false;
    Vehicle vehicle = (Vehicle) object;
    return Objects.equals(this.brand, vehicle.brand) && Objects.equals(this.type, vehicle.brand);
  }

  @Override
  public String toString() {
    return "Vehicle[brand -> " + brand + "type => " + type + "]";
  }

  @Override
  public int hashCode() {
    return Objects.hash(brand, type);
  }
}
