package day.Plantilla.controller;

import day.Plantilla.controller.request.EntidadRequest;
import day.Plantilla.model.Entidad;
import day.Plantilla.service.IEntidadService;
import day.Plantilla.utils.ApiRoutes;
import day.Plantilla.utils.Mensajes;
import day.Plantilla.utils.exceptions.NotFoundException;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Log4j2
@RestController
@AllArgsConstructor
@RequestMapping(ApiRoutes.EntidadRoutes.BASE)
public class EntidadController {

    private IEntidadService service;

    @PostMapping(ApiRoutes.EntidadRoutes.add)
    public ResponseEntity<Entidad> add(@RequestBody EntidadRequest request) throws RuntimeException {
        Entidad entidad = new Entidad();
        log.info("EntidadController-add {}", request.toString());
        entidad = service.add(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(entidad);
    }

    @GetMapping()
    public ResponseEntity<List<Entidad>> getAll() {
        List<Entidad> entidads = service.getAll();
        return ResponseEntity.status(HttpStatus.OK).body(entidads);
    }

    @PutMapping(ApiRoutes.EntidadRoutes.edit)
    public ResponseEntity<Entidad> edit(@PathVariable int id, @RequestBody EntidadRequest request) throws NotFoundException {
        Entidad entidad = new Entidad();
        log.info("EntidadController-edit {}", request.toString());
        entidad = service.edit(id, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(entidad);
    }

    @DeleteMapping(ApiRoutes.EntidadRoutes.delete)
    public ResponseEntity<String> delete(@PathVariable int id) {
        service.deleteById(id);
        return ResponseEntity.status(HttpStatus.OK).body(Mensajes.delete);
    }

}
