package com.typeb.hello_world_api.controller;


import com.typeb.hello_world_api.dto.ErrorResponse;
import com.typeb.hello_world_api.dto.MessageResponse;
import com.typeb.hello_world_api.service.HelloWorldService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hello-world")
public class HelloWorldController {

  private final HelloWorldService helloWorldService;

  public HelloWorldController(HelloWorldService helloWorldService) {
    this.helloWorldService = helloWorldService;
  }

  @GetMapping
  public ResponseEntity<?> sayHello(@RequestParam(required = false) String name) {
    if (!helloWorldService.isValidName(name)) {
      return ResponseEntity
          .badRequest()
          .body(new ErrorResponse("Invalid Input"));
    }

    String formattedName = helloWorldService.formatName(name);

    return ResponseEntity.ok(new MessageResponse("Hello " + formattedName));
  }
}