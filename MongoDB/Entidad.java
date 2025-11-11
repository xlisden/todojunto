package com.example.demo.entidades;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDate;

@Document(collection = "Entidad")
public class Entidad {

    @Id
    private Integer id;
    private String nombre;
    private LocalDate fechaRegistro;
    private boolean activo;

}
