package com.banco.gestorbancario.servicio;

import com.banco.gestorbancario.entidad.Transaccion;
import java.util.List;

public interface ITransaccionServicio {

    Transaccion realizarDeposito(Long cuentaId, Double monto);

    Transaccion realizarRetiro(Long cuentaId, Double monto);

    Transaccion realizarTransferencia(Long cuentaOrigenId, Long cuentaDestinoId, Double monto);

    Transaccion obtenerTransaccionPorId(Long id);

    List<Transaccion> listarTransacciones();

}
