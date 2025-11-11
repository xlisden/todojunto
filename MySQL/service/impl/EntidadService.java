package day.Plantilla.service.impl;

import day.Plantilla.controller.request.EntidadRequest;
import day.Plantilla.model.Entidad;
import day.Plantilla.repository.IEntidadRepository;
import day.Plantilla.service.IEntidadService;
import day.Plantilla.utils.exceptions.NotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.util.List;

@Log4j2
@Service
@AllArgsConstructor
public class EntidadService implements IEntidadService {

    private IEntidadRepository repository;

    @Override
    @Transactional
    public Entidad add(EntidadRequest request) {
        Entidad entidad = new Entidad();
        entidad.setNombre(request.getNombre());
        entidad.setNota(request.getNota());
        return repository.save(entidad);
    }

    @Override
    public List<Entidad> getAll() {
        return (List<Entidad>) repository.findAll();
    }

    @Override
    public Entidad getById(int id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("No se encontro el entidad con id " + id));
    }

    @Override
    public void deleteById(int id) {
        Entidad entidad = getById(id);
        repository.deleteById(entidad.getId());
    }

    @Override
    public Entidad edit(int id, EntidadRequest request) {
        Entidad entidad = getById(id);
        entidad.setNombre(request.getNombre());
        entidad.setNota(request.getNota());
        return repository.save(entidad);
    }
}
