package com.ssp.dto;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class MyDto {
  @Value("${url.base}")
  String myProperty;

  public String getMyProperty() {
    return myProperty;
  }
}
