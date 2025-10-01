package com.example;

import akka.javasdk.DependencyProvider;
import akka.javasdk.ServiceSetup;
import akka.javasdk.annotations.Setup;
import com.example.transfer.application.FraudDetectionService;

@Setup
public class Bootstrap implements ServiceSetup {

  @Override
  public DependencyProvider createDependencyProvider() {
    return new DependencyProvider() {
      @Override
      public <T> T getDependency(Class<T> clazz) {
        if (clazz == FraudDetectionService.class) {
          return (T) new FraudDetectionService();
        } else {
          throw new RuntimeException("No such dependency found: " + clazz);
        }
      }
    };
  }
}