package com.equipos.ms.service;

import com.equipos.ms.model.Equipo;
import com.equipos.ms.repository.EquipoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class EquipoService {

    private final EquipoRepository repository;

    public List<Equipo> obtenerTodos() {
        log.info("Consultando todos los equipos");
        return repository.findAll();
    }

    public Equipo guardar(Equipo equipo) {
        log.info("Guardando nuevo equipo: {}", equipo.getNombre());
        return repository.save(equipo);
    }

    public void eliminarPorId(Long id) {
        Equipo equipo = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipo no encontrado con id: " + id));
        repository.delete(equipo);
    }
}
