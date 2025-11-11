package day.PlantillaSinLimpiar.repository;

import day.PlantillaSinLimpiar.model.Alumno;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.io.Serializable;

@Repository
public interface IAlumnoRepository extends CrudRepository<Alumno, Serializable> {
}
