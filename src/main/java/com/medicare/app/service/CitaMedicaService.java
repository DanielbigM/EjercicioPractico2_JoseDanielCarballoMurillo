package com.medicare.app.service;

import com.medicare.app.domain.CitaMedica;
import java.time.LocalDate;
import java.util.List;

public interface CitaMedicaService {

    List<CitaMedica> listarTodas();

    CitaMedica guardar(CitaMedica cita);

    CitaMedica obtenerPorId(Long id);

    void eliminarPorId(Long id);

    List<CitaMedica> filtrarPorEstado(Boolean activa);

    List<CitaMedica> filtrarPorRangoFechas(LocalDate inicio, LocalDate fin);

    List<CitaMedica> buscarPorEspecialidad(String especialidad);

    Long contarActivas();
}
