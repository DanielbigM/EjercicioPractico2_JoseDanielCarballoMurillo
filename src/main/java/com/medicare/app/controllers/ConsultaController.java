package com.medicare.app.controllers;

import com.medicare.app.service.CitaMedicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/consultas")
public class ConsultaController {

    @Autowired
    private CitaMedicaService citaService;

    @GetMapping
    public String index(Model model) {
        model.addAttribute("totalActivas", citaService.contarActivas());
        return "consultas/index";
    }

    @GetMapping("/por-estado")
    public String filtrarPorEstado(@RequestParam("activa") Boolean activa, Model model) {
        model.addAttribute("citasList", citaService.filtrarPorEstado(activa));
        model.addAttribute("totalActivas", citaService.contarActivas());
        return "consultas/index";
    }

    @GetMapping("/por-fechas")
    public String filtrarPorFechas(
            @RequestParam("inicio") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam("fin") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin,
            Model model) {
        model.addAttribute("citasList", citaService.filtrarPorRangoFechas(inicio, fin));
        model.addAttribute("totalActivas", citaService.contarActivas());
        return "consultas/index";
    }

    @GetMapping("/por-especialidad")
    public String filtrarPorEspecialidad(@RequestParam("texto") String texto, Model model) {
        model.addAttribute("citasList", citaService.buscarPorEspecialidad(texto));
        model.addAttribute("totalActivas", citaService.contarActivas());
        return "consultas/index";
    }
}
