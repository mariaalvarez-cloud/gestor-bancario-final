package com.banco.gestorbancario.excepcion;

import java.time.LocalDateTime;

public class ErrorRespuesta {
    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String mensaje;
    private String ruta;

    public ErrorRespuesta(LocalDateTime timestamp, int status, String error, String mensaje, String ruta) {
        this.timestamp = timestamp;
        this.status = status;
        this.error = error;
        this.mensaje = mensaje;
        this.ruta = ruta;
    }

    public LocalDateTime getTimestamp() { return timestamp; }
    public int getStatus() { return status; }
    public String getError() { return error; }
    public String getMensaje() { return mensaje; }
    public String getRuta() { return ruta; }
}
