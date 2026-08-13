package com.medicare.app.repository;

import com.medicare.app.domain.CitaMedica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface CitaMedicaRepository extends JpaRepository<CitaMedica, Long> {

    // Consulta avanzada 2: Citas por estado (activa/inactiva)[cite: 1]
    List<CitaMedica> findByActiva(Boolean activa);

    // Consulta avanzada 3: Citas por rango de fechas[cite: 1]
    @Query("SELECT c FROM CitaMedica c WHERE c.fecha BETWEEN :inicio AND :fin")
    List<CitaMedica> filtrarPorRangoFechas(@Param("inicio") LocalDate inicio, @Param("fin") LocalDate fin);

    // Consulta avanzada 4: Búsqueda parcial por especialidad[cite: 1]
    @Query("SELECT c FROM CitaMedica c WHERE LOWER(c.especialidad) LIKE LOWER(CONCAT('%', :texto, '%'))")
    List<CitaMedica> buscarPorEspecialidadContiene(@Param("texto") String texto);

    // Consulta avanzada 5: Conteo de citas activas[cite: 1]
    @Query("SELECT COUNT(c) FROM CitaMedica c WHERE c.activa = true")
    Long contarCitasActivas();
}
