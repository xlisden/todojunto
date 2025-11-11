package day.PlantillaSinLimpiar.service.impl;

import day.PlantillaSinLimpiar.controller.request.AlumnoRequest;
import day.PlantillaSinLimpiar.model.Alumno;
import day.PlantillaSinLimpiar.repository.IAlumnoRepository;
import day.PlantillaSinLimpiar.service.IAlumnoService;
import day.PlantillaSinLimpiar.utils.exceptions.NotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.util.List;

@Log4j2
@Service
@AllArgsConstructor
public class AlumnoService implements IAlumnoService {

    private IAlumnoRepository repository;

    @Override
    @Transactional
    public Alumno add(AlumnoRequest request) {
        Alumno alumno = new Alumno();
        alumno.setNombre(request.getNombre());
        alumno.setNota(request.getNota());
        return repository.save(alumno);
    }

    @Override
    public List<Alumno> getAll() {
        return (List<Alumno>) repository.findAll();
    }

    @Override
    public Alumno getById(int id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("No se encontro el alumno con id " + id));
    }

    @Override
    public void deleteById(int id) {
        Alumno alumno = getById(id);
        repository.deleteById(alumno.getId());
    }

    @Override
    public Alumno edit(int id, AlumnoRequest request) {
        Alumno alumno = getById(id);
        alumno.setNombre(request.getNombre());
        alumno.setNota(request.getNota());
        return repository.save(alumno);
    }
}
