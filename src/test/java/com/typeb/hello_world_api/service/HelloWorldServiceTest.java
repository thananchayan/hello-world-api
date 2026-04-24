package com.typeb.hello_world_api.service;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HelloWorldServiceTest {

  private final HelloWorldService service = new HelloWorldService();

  @Test
  void shouldReturnTrueWhenNameStartsWithAtoM() {
    assertTrue(service.isValidName("alice"));
    assertTrue(service.isValidName("Mary"));
    assertTrue(service.isValidName("michael"));
  }

  @Test
  void shouldReturnFalseWhenNameStartsWithNtoZ() {
    assertFalse(service.isValidName("nancy"));
    assertFalse(service.isValidName("Zara"));
  }

  @Test
  void shouldReturnFalseWhenNameIsMissingOrEmpty() {
    assertFalse(service.isValidName(null));
    assertFalse(service.isValidName(""));
    assertFalse(service.isValidName("   "));
  }

  @Test
  void shouldFormatNameWithCapitalFirstLetter() {
    assertEquals("Alice", service.formatName("alice"));
    assertEquals("Bob", service.formatName(" bob "));
  }
}