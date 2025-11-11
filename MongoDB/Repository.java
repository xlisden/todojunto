package com.example.demo.repositorios;

import com.example.demo.entidades.Entidad;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EntidadRepository extends MongoRepository<Entidad, String> {

    List<Entidad> findByNombreAndActivo(String nombre, boolean activo);

    @Query("{ 'nombre': ?0, 'activo': ?1 }")
    List<Entidad> buscarPorNombreYActivo(String nombre, boolean activo);
}
