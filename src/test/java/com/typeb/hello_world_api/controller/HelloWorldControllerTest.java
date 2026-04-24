package com.typeb.hello_world_api.controller;


import com.typeb.hello_world_api.service.HelloWorldService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.http.MediaType.APPLICATION_JSON;

@WebMvcTest(HelloWorldController.class)
@Import(HelloWorldService.class)
class HelloWorldControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @Test
  void shouldReturnHelloMessageForValidName() throws Exception {
    mockMvc.perform(get("/hello-world")
            .param("name", "alice"))
        .andExpect(status().isOk())
        .andExpect(content().contentTypeCompatibleWith(APPLICATION_JSON))
        .andExpect(jsonPath("$.message").value("Hello Alice"));
  }

  @Test
  void shouldReturnBadRequestForSecondHalfAlphabetName() throws Exception {
    mockMvc.perform(get("/hello-world")
            .param("name", "nancy"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.error").value("Invalid Input"));
  }

  @Test
  void shouldReturnBadRequestWhenNameMissing() throws Exception {
    mockMvc.perform(get("/hello-world"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.error").value("Invalid Input"));
  }

  @Test
  void shouldReturnBadRequestWhenNameEmpty() throws Exception {
    mockMvc.perform(get("/hello-world")
            .param("name", ""))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.error").value("Invalid Input"));
  }
}
