package com.duoc.medical_appointment_service.controller;

import com.duoc.medical_appointment_service.model.CitaMedica;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class CitaMedicaController {

    private List<CitaMedica> citas = new ArrayList<>();

    public CitaMedicaController() {
        citas.add(new CitaMedica(1, "Ana Perez", "Dr. Silva", "2026-03-28", "10:00", "Programada"));
        citas.add(new CitaMedica(2, "Luis Torres", "Dra. Munoz", "2026-03-28", "11:00", "Cancelada"));
        citas.add(new CitaMedica(3, "Valentina Soto", "Dr. Rojas", "2026-03-29", "09:30", "Programada"));
    }

    @GetMapping("/citas")
    public List<CitaMedica> obtenerCitas() {
        return citas;
    }

    @GetMapping("/citas/{id}")
    public CitaMedica obtenerCita(@PathVariable int id) {
        for (CitaMedica c : citas) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    @GetMapping("/citas/estado/{estado}")
    public List<CitaMedica> obtenerPorEstado(@PathVariable String estado) {
        List<CitaMedica> resultado = new ArrayList<>();

        for (CitaMedica c : citas) {
            if (c.getEstado().equalsIgnoreCase(estado)) {
                resultado.add(c);
            }
        }

        return resultado;
    }

    @GetMapping("/citas/disponibilidad/{fecha}")
    public List<CitaMedica> obtenerPorFecha(@PathVariable String fecha) {
        List<CitaMedica> resultado = new ArrayList<>();

        for (CitaMedica c : citas) {
            if (c.getFecha().equalsIgnoreCase(fecha)) {
                resultado.add(c);
            }
        }

        return resultado;
    }
}
