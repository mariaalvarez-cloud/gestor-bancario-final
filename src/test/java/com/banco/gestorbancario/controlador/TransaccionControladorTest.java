package com.banco.gestorbancario.controlador;

import com.banco.gestorbancario.entidad.Transaccion;
import com.banco.gestorbancario.entidad.TipoTransaccion;
import com.banco.gestorbancario.servicio.ITransaccionServicio;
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

class TransaccionControladorTest {

    private MockMvc mockMvc;

    @Mock
    private ITransaccionServicio transaccionServicio;

    @InjectMocks
    private TransaccionControlador transaccionControlador;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(transaccionControlador).build();
    }

    @Test
    void realizarDeposito_exitoso() throws Exception {
        Transaccion transaccion = new Transaccion();
        transaccion.setId(1L);
        transaccion.setTipo(TipoTransaccion.DEPOSITO);
        transaccion.setMonto(500.0);

        when(transaccionServicio.realizarDeposito(1L, 500.0)).thenReturn(transaccion);

        mockMvc.perform(post("/transacciones/deposito/1")
                        .param("monto", "500")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.tipo").value("DEPOSITO"))
                .andExpect(jsonPath("$.monto").value(500.0));
    }

    @Test
    void listarTransacciones_exitoso() throws Exception {
        Transaccion transaccion = new Transaccion();
        transaccion.setId(1L);
        transaccion.setTipo(TipoTransaccion.RETIRO);
        transaccion.setMonto(200.0);

        when(transaccionServicio.listarTransacciones()).thenReturn(Collections.singletonList(transaccion));

        mockMvc.perform(get("/transacciones"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].tipo").value("RETIRO"))
                .andExpect(jsonPath("$[0].monto").value(200.0));
    }
}
