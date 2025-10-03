package com.banco.gestorbancario.controlador;

import com.banco.gestorbancario.entidad.CuentaBancaria;
import com.banco.gestorbancario.servicio.ICuentaServicio;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class CuentaControladorTest {

    private MockMvc mockMvc;

    @Mock
    private ICuentaServicio cuentaServicio;

    @InjectMocks
    private CuentaControlador cuentaControlador;

    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(cuentaControlador).build();
        objectMapper = new ObjectMapper();
    }

    @Test
    void crearCuenta_exitoso() throws Exception {
        CuentaBancaria cuenta = new CuentaBancaria();
        cuenta.setId(1L);
        cuenta.setNumeroCuenta("12345");
        cuenta.setSaldo(1000.0);

        when(cuentaServicio.crearCuenta(any(CuentaBancaria.class), any(Long.class))).thenReturn(cuenta);

        mockMvc.perform(post("/cuentas/usuario/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cuenta)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.numeroCuenta").value("12345"));
    }

    @Test
    void listarCuentas_exitoso() throws Exception {
        CuentaBancaria cuenta = new CuentaBancaria();
        cuenta.setId(1L);
        cuenta.setNumeroCuenta("12345");
        cuenta.setSaldo(1000.0);

        when(cuentaServicio.listarCuentas()).thenReturn(Collections.singletonList(cuenta));

        mockMvc.perform(get("/cuentas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].numeroCuenta").value("12345"));
    }
}
