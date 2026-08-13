package com.medicare.app.serviceimpl;

import com.medicare.app.domain.CitaMedica;
import com.medicare.app.repository.CitaMedicaRepository;
import com.medicare.app.service.CitaMedicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class CitaMedicaServiceImpl implements CitaMedicaService {

    @Autowired
    private CitaMedicaRepository citaRepo;

    @Override
    public List<CitaMedica> listarTodas() {
        return citaRepo.findAll();
    }

    @Override
    public CitaMedica guardar(CitaMedica cita) {
        return citaRepo.save(cita);
    }

    @Override
    public CitaMedica obtenerPorId(Long id) {
        return citaRepo.findById(id).orElse(null);
    }

    @Override
    public void eliminarPorId(Long id) {
        citaRepo.deleteById(id);
    }

    @Override
    public List<CitaMedica> filtrarPorEstado(Boolean activa) {
        return citaRepo.findByActiva(activa);
    }

    @Override
    public List<CitaMedica> filtrarPorRangoFechas(LocalDate inicio, LocalDate fin) {
        return citaRepo.filtrarPorRangoFechas(inicio, fin);
    }

    @Override
    public List<CitaMedica> buscarPorEspecialidad(String especialidad) {
        return citaRepo.buscarPorEspecialidadContiene(especialidad);
    }

    @Override
    public Long contarActivas() {
        return citaRepo.contarCitasActivas();
    }
}
