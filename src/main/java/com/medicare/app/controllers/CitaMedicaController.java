package com.medicare.app.controllers;

import com.medicare.app.domain.CitaMedica;
import com.medicare.app.service.CitaMedicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/citas")
public class CitaMedicaController {

    @Autowired
    private CitaMedicaService citaService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("citas", citaService.listarTodas());
        return "citas/index";
    }

    @GetMapping({"/crear", "/nueva", "/nuevo"})
    public String crear(Model model) {
        model.addAttribute("cita", new CitaMedica());
        return "citas/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("cita") CitaMedica cita) {
        citaService.guardar(cita);
        return "redirect:/citas";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model) {
        model.addAttribute("cita", citaService.obtenerPorId(id));
        return "citas/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id") Long id) {
        citaService.eliminarPorId(id);
        return "redirect:/citas";
    }
}