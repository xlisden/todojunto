package day.Plantilla.service;

import day.Plantilla.controller.request.EntidadRequest;
import day.Plantilla.model.Entidad;

import java.util.List;

public interface IEntidadService {

    public Entidad add(EntidadRequest request);

    public List<Entidad> getAll();

    public Entidad getById(int id);

    public void deleteById(int id);

    public Entidad edit(int id, EntidadRequest request);

}
