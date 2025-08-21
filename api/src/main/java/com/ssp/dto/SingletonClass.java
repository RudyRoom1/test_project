package com.ssp.dto;

public class SingletonClass {
  private SingletonClass() {}

  private static class SingletonHelper {
    private static final SingletonClass instance = new SingletonClass();
  }

  public static SingletonClass getInstance() {
    return SingletonHelper.instance;
  }
}
