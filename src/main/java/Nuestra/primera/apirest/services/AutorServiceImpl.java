package Nuestra.primera.apirest.services;

import Nuestra.primera.apirest.entities.Autor;
import Nuestra.primera.apirest.repositories.AutorRepository;
import Nuestra.primera.apirest.repositories.BaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorServiceImpl
        extends BaseServiceImpl<Autor, Long>
        implements AutorService {

    public AutorServiceImpl(AutorRepository autorRepository) {
        super(autorRepository);
    }
}