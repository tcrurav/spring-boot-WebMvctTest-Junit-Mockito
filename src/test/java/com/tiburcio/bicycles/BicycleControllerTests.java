package com.tiburcio.bicycles;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import com.tiburcio.bicycles.controllers.BicycleController;
import com.tiburcio.bicycles.entities.Bicycle;
import com.tiburcio.bicycles.services.BicycleService;

import tools.jackson.databind.ObjectMapper;

@WebMvcTest(BicycleController.class)
public class BicycleControllerTests {
	
  @MockitoBean
  private BicycleService bicycleService;

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @Test
  void shouldCreateBicycle() throws Exception {
    Bicycle bicycle = new Bicycle("BH", "Sky");

    when(bicycleService.save(any(Bicycle.class))).thenReturn(bicycle);
    mockMvc.perform(post("/api/bicycles").contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(bicycle)))
        .andExpect(status().isCreated())
        .andDo(print());
  }

  @Test
  void shouldReturnBicycle() throws Exception {
    long id = 1L;
    Bicycle bicycle = new Bicycle(id, "BH", "Sky");

    when(bicycleService.findById(id)).thenReturn(Optional.of(bicycle));
    mockMvc.perform(get("/api/bicycles/{id}", id)).andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value(id))
        .andExpect(jsonPath("$.brand").value(bicycle.getBrand()))
        .andExpect(jsonPath("$.model").value(bicycle.getModel()))
        .andDo(print());
  }

  @Test
  void shouldReturnNotFoundBicycle() throws Exception {
    long id = 1L;

    when(bicycleService.findById(id)).thenReturn(Optional.empty());
    mockMvc.perform(get("/api/bicycles/{id}", id))
         .andExpect(status().isNotFound())
         .andDo(print());
  }

  @Test
  void shouldReturnListOfBicycles() throws Exception {
    List<Bicycle> bicycles = new ArrayList<>(
        Arrays.asList(new Bicycle(1, "BH", "Sky"),
            new Bicycle(2, "Orbea", "Heaven"),
            new Bicycle(3, "Decathlon", "Space")));

    when(bicycleService.findAll()).thenReturn(bicycles);
    mockMvc.perform(get("/api/bicycles"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.size()").value(bicycles.size()))
        .andDo(print());
  }

  @Test
  void shouldReturnListOfBicyclesWithFilter() throws Exception {
    List<Bicycle> bicycles = new ArrayList<>(
        Arrays.asList(new Bicycle(1, "BH", "Sky"),
        		new Bicycle(2, "Orbea", "Heaven"),
                new Bicycle(3, "Decathlon", "Space")));

    String brand = "BH";
    MultiValueMap<String, String> paramsMap = new LinkedMultiValueMap<>();
    paramsMap.add("brand", brand);

    when(bicycleService.findByBrandContaining(brand)).thenReturn(bicycles);
    mockMvc.perform(get("/api/bicycles").params(paramsMap))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.size()").value(bicycles.size()))
        .andDo(print());

    bicycles = Collections.emptyList();

    when(bicycleService.findByBrandContaining(brand)).thenReturn(bicycles);
    mockMvc.perform(get("/api/bicycles").params(paramsMap))
        .andExpect(status().isNoContent())
        .andDo(print());
  }
  
  @Test
  void shouldReturnNoContentWhenFilter() throws Exception {
    String brand = "Golfito";
    MultiValueMap<String, String> paramsMap = new LinkedMultiValueMap<>();
    paramsMap.add("brand", brand);
    
    List<Bicycle> bicycles = Collections.emptyList();

    when(bicycleService.findByBrandContaining(brand)).thenReturn(bicycles);
    mockMvc.perform(get("/api/bicycles").params(paramsMap))
        .andExpect(status().isNoContent())
        .andDo(print());
  }

  @Test
  void shouldUpdateBicycle() throws Exception {
    long id = 1L;

    Bicycle bicycle = new Bicycle(id, "BH", "Sky");
    Bicycle updatedbicycle = new Bicycle(id, "BH", "Sky");

    when(bicycleService.findById(id)).thenReturn(Optional.of(bicycle));
    when(bicycleService.save(any(Bicycle.class))).thenReturn(updatedbicycle);

    mockMvc.perform(put("/api/bicycles/{id}", id).contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(updatedbicycle)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.brand").value(updatedbicycle.getBrand()))
        .andExpect(jsonPath("$.model").value(updatedbicycle.getModel()))
        .andDo(print());
  }
  
  @Test
  void shouldReturnNotFoundUpdateBicycle() throws Exception {
    long id = 1L;

    Bicycle updatedbicycle = new Bicycle(id, "BH", "Sky");

    when(bicycleService.findById(id)).thenReturn(Optional.empty());
    when(bicycleService.save(any(Bicycle.class))).thenReturn(updatedbicycle);

    mockMvc.perform(put("/api/bicycles/{id}", id).contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(updatedbicycle)))
        .andExpect(status().isNotFound())
        .andDo(print());
  }
  
  @Test
  void shouldDeleteBicycle() throws Exception {
    long id = 1L;

    doNothing().when(bicycleService).deleteById(id);
    mockMvc.perform(delete("/api/bicycles/{id}", id))
         .andExpect(status().isNoContent())
         .andDo(print());
  }
  
  @Test
  void shouldDeleteAllBicycles() throws Exception {
    doNothing().when(bicycleService).deleteAll();
    mockMvc.perform(delete("/api/bicycles"))
         .andExpect(status().isNoContent())
         .andDo(print());
  }
}
