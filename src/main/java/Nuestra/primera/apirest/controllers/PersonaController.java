package Nuestra.primera.apirest.controllers;

import Nuestra.primera.apirest.entities.Persona;
import Nuestra.primera.apirest.services.PersonaServiceImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@CrossOrigin(origins = "*")
@RequestMapping(path = "api/v1/personas")
public class PersonaController extends BaseControllerImpl<Persona, PersonaServiceImpl> {

    @GetMapping("/search")
    public ResponseEntity<?> search(@RequestParam String filtro) {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(servicio.search(filtro));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(("{\"error\": \"" + e.getMessage() + "\"}"));
        }
    }

    @GetMapping("/searchPaged")
    public ResponseEntity<?> search(@RequestParam String filtro, Pageable pageable) {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(servicio.search(filtro, pageable));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(("{\"error\": \"" + e.getMessage() + "\"}"));
        }
    }


}

//@RestController
//@CrossOrigin(origins = "*")
//@RequestMapping(path = "/api/v1/personas")
//public class PersonaController {
//
//    private final PersonaServiceImpl personaServiceImpl;
//
//    public PersonaController(PersonaServiceImpl personaServiceImpl){
//        this.personaServiceImpl = personaServiceImpl;
//    }
//
//    // 🔹 GET ALL
//    @GetMapping
//    public ResponseEntity<?> getAll() throws Exception {
//        return ResponseEntity.status(HttpStatus.OK)
//                .body(personaServiceImpl.findAll());
//    }
//
//    // 🔹 GET BY ID
//    @GetMapping("/{id}")
//    public ResponseEntity<?> getOne(@PathVariable Long id) throws Exception {
//        return ResponseEntity.status(HttpStatus.OK)
//                .body(personaServiceImpl.findById(id));
//    }
//
//    // 🔹 CREATE
//    @PostMapping
//    public ResponseEntity<?> save(@RequestBody Persona entity) throws Exception {
//        return ResponseEntity.status(HttpStatus.CREATED)
//                .body(personaServiceImpl.save(entity));
//    }
//
//    // 🔹 UPDATE
//    @PutMapping("/{id}")
//    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Persona entity) throws Exception {
//        return ResponseEntity.status(HttpStatus.OK)
//                .body(personaServiceImpl.update(id, entity));
//    }
//
//    // 🔹 DELETE
//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> delete(@PathVariable Long id) throws Exception {
//        personaServiceImpl.delete(id);
//        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
//    }
//}