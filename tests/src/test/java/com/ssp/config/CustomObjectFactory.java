package com.ssp.config;

import io.cucumber.core.backend.ObjectFactory;
import io.cucumber.spring.SpringFactory;

public final class CustomObjectFactory implements ObjectFactory {
  private final SpringFactory springFactory = new SpringFactory();

  @Override
  public void start() { springFactory.start(); }

  @Override
  public void stop() { springFactory.stop(); }

  @Override
  public boolean addClass(Class<?> glueCodeClass) {
    return springFactory.addClass(glueCodeClass);
  }

  @Override
  public <T> T getInstance(Class<T> glueCodeClass) {
    return springFactory.getInstance(glueCodeClass);
  }
}