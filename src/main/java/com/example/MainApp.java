package com.example;

import org.apache.camel.main.Main;

public class MainApp {
  public static void main(String[] args) throws Exception {
    Main m = new Main();
    m.configure().addRoutesBuilder(new Routes());
    m.run();
  }
}
