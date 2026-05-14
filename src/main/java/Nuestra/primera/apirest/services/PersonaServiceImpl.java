package Nuestra.primera.apirest.services;

import Nuestra.primera.apirest.entities.Localidad;
import Nuestra.primera.apirest.entities.Persona;
import Nuestra.primera.apirest.repositories.BaseRepository;
import Nuestra.primera.apirest.repositories.LocalidadRepository;
import Nuestra.primera.apirest.repositories.PersonaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonaServiceImpl extends BaseServiceImpl<Persona, Long> implements PersonaService {

    @Autowired
    private PersonaRepository personaRepository;

    public PersonaServiceImpl(BaseRepository<Persona, Long> baseRepository) { super(baseRepository); }

    @Override
    public List<Persona> search(String filtro) throws Exception {
        try {
           // List<Persona> personas = personaRepository.findByNombreContainingOrApellidoContaining(filtro, filtro);
            //List<Persona> personas = personaRepository.search(filtro);
            List<Persona> personas = personaRepository.searchNativo(filtro);
            return personas;
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    public Page<Persona> search(String filtro, Pageable pageable) throws Exception {
        try {
            // List<Persona> personas = personaRepository.findByNombreContainingOrApellidoContaining(filtro, filtro);
            //List<Persona> personas = personaRepository.search(filtro);
            Page<Persona> personas = personaRepository.searchNativo(filtro,pageable);
            return personas;
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }
}



//@Service
//public class PersonaServiceImpl extends BaseServiceImpl<Persona, Long> implements PersonaService {
//
//    @Autowired
//    private PersonaRepository personaRepository;
//
//    @Autowired
//    private LocalidadRepository localidadRepository;
//
//    public PersonaServiceImpl(PersonaRepository personaRepository) {
//        super(personaRepository);
//        this.personaRepository = personaRepository;
//    }
//
//    @Override
//    public Persona save(Persona persona) throws Exception {
//
//        // 🔴 Resolver Localidad
//        if (persona.getDomicilio() != null && persona.getDomicilio().getLocalidad() != null) {
//
//            Long idLoc = persona.getDomicilio().getLocalidad().getId();
//
//            Localidad localidad = localidadRepository.findById(idLoc)
//                    .orElseThrow(() -> new Exception("Localidad no encontrada"));
//
//            persona.getDomicilio().setLocalidad(localidad);
//        }
//
//        return personaRepository.save(persona);
//    }
//}