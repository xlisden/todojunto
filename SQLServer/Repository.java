package com.example.demo.repositorios;

import com.example.demo.entidades.Entidad;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface EntidadRepository extends JpaRepository<Entidad, Integer> {

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO Profesor (lugar, fecha_contratacion) VALUES (:lugar, :fecha)", nativeQuery = true)
    void insertarProfesor(@Param("lugar") String lugar, @Param("fecha") LocalDate fecha);

    @Query(value = "SELECT * FROM Profesor", nativeQuery = true)
    List<Entidad> obtenerTodos();

    @Query(value = "SELECT * FROM Profesor WHERE id = :id", nativeQuery = true)
    Optional<Entidad> obtenerPorId(@Param("id") Integer id);

    @Modifying
    @Transactional
    @Query(value = "UPDATE Profesor SET lugar = :lugar, fecha_contratacion = :fecha WHERE id = :id", nativeQuery = true)
    int actualizarProfesor(@Param("id") Integer id,
                           @Param("lugar") String lugar,
                           @Param("fecha") LocalDate fecha);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM Profesor WHERE id = :id", nativeQuery = true)
    int eliminarProfesor(@Param("id") Integer id);
}
