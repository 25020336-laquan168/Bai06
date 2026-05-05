package com.lab;

public final class DependencyCacheDemo {
  public String normalizeName(String name) {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("Name is required");
    }
    return name.trim().toLowerCase();
  }
}
