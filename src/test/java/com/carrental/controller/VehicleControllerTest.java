package com.carrental.controller;

import com.carrental.model.Car;
import com.carrental.service.VehicleService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import java.util.List;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(VehicleController.class)
class VehicleControllerTest {
    @Autowired MockMvc mockMvc;
    @MockitoBean VehicleService vehicleService;

    @Test
    void getAllVehiclesReturns200() throws Exception {
        when(vehicleService.getAll()).thenReturn(List.of(new Car("V-1", "Toyota", "Corolla", 2023, 50, "B-1", true, 4)));
        mockMvc.perform(get("/api/vehicles")).andExpect(status().isOk());
    }

    @Test
    void searchVehiclesByTypeReturns200() throws Exception {
        when(vehicleService.searchByType("CAR")).thenReturn(List.of(new Car("V-1", "Toyota", "Corolla", 2023, 50, "B-1", true, 4)));
        mockMvc.perform(get("/api/vehicles?type=CAR")).andExpect(status().isOk());
    }
}