package com.lab;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DependencyCacheDemoTest {
  @Test
  void normalizesName() {
    assertEquals("maven", new DependencyCacheDemo().normalizeName(" Maven "));
  }
}
