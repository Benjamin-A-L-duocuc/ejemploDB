package ejemplo.persistencia.service;
import ejemplo.persistencia.model.Persona;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import ejemplo.persistencia.repository.PersonaRepository;
import jakarta.transaction.Transactional;

@Transactional
@Service
public class PersonaService {
    @Autowired
    private PersonaRepository personaRepository;

    public Persona crear(Persona persona){
        return personaRepository.save(persona);
    }

    public List<Persona> listarTodas() {
        return personaRepository.findAll();
    }

    public void eliminarPersona(Long id) {
        personaRepository.deleteById(id);
    }


    
}
