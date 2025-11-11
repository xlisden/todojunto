package day.PlantillaSinLimpiar.service;

import day.PlantillaSinLimpiar.controller.request.AlumnoRequest;
import day.PlantillaSinLimpiar.model.Alumno;

import java.util.List;

public interface IAlumnoService {

    public Alumno add(AlumnoRequest request);

    public List<Alumno> getAll();

    public Alumno getById(int id);

    public void deleteById(int id);

    public Alumno edit(int id, AlumnoRequest request);

}
