package Nuestra.primera.apirest.services;

import Nuestra.primera.apirest.entities.Localidad;
import Nuestra.primera.apirest.repositories.BaseRepository;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;

import java.util.List;




@Service

public class LocalidadServiceImpl
        extends BaseServiceImpl<Localidad, Long>
        implements LocalidadService {

    public LocalidadServiceImpl(BaseRepository<Localidad, Long> baseRepository){
        super(baseRepository);
    }
}
