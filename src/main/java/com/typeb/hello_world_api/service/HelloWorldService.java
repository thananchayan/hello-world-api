package com.typeb.hello_world_api.service;

import org.springframework.stereotype.Service;

@Service
public class HelloWorldService {

  public boolean isValidName(String name) {
    if (name == null || name.trim().isEmpty()) {
      return false;
    }

    char firstChar = name.trim().charAt(0);

    return (firstChar >= 'A' && firstChar <= 'M')
        || (firstChar >= 'a' && firstChar <= 'm');
  }

  public String formatName(String name) {
    String trimmedName = name.trim();

    return trimmedName.substring(0, 1).toUpperCase()
        + trimmedName.substring(1);
  }
}
