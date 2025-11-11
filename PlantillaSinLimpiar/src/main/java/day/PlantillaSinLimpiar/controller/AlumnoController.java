package day.PlantillaSinLimpiar.controller;

import day.PlantillaSinLimpiar.controller.request.AlumnoRequest;
import day.PlantillaSinLimpiar.model.Alumno;
import day.PlantillaSinLimpiar.service.IAlumnoService;
import day.PlantillaSinLimpiar.utils.ApiRoutes;
import day.PlantillaSinLimpiar.utils.Mensajes;
import day.PlantillaSinLimpiar.utils.exceptions.NotFoundException;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Log4j2
@RestController
@AllArgsConstructor
@RequestMapping(ApiRoutes.AlumnoRoutes.BASE)
public class AlumnoController {

    private IAlumnoService service;

    @PostMapping(ApiRoutes.AlumnoRoutes.add)
    public ResponseEntity<Alumno> add(@RequestBody AlumnoRequest request) throws RuntimeException {
        Alumno alumno = new Alumno();
        log.info("AlumnoController-add {}", request.toString());
        alumno = service.add(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(alumno);
    }

    @GetMapping()
    public ResponseEntity<List<Alumno>> getAll() {
        List<Alumno> alumnos = service.getAll();
        return ResponseEntity.status(HttpStatus.OK).body(alumnos);
    }

    @PutMapping(ApiRoutes.AlumnoRoutes.edit)
    public ResponseEntity<Alumno> edit(@PathVariable int id, @RequestBody AlumnoRequest request) throws NotFoundException {
        Alumno alumno = new Alumno();
        log.info("AlumnoController-edit {}", request.toString());
        alumno = service.edit(id, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(alumno);
    }

    @DeleteMapping(ApiRoutes.AlumnoRoutes.delete)
    public ResponseEntity<String> delete(@PathVariable int id) {
        service.deleteById(id);
        return ResponseEntity.status(HttpStatus.OK).body(Mensajes.delete);
    }

}
