package ejemplo.persistencia.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

import ejemplo.persistencia.model.Persona;
import ejemplo.persistencia.service.PersonaService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("api/v1/personas")
public class PersonaControler {
    @Autowired
    private PersonaService personaService;

    @PostMapping
    public Persona postPersona(@RequestBody Persona persona) {
        return personaService.crear(persona);
    }

    @GetMapping
    public List<Persona> getPersonas() {
        return personaService.listarTodas();
    }
    
    @DeleteMapping("delete/{id}")
    public void deletePersona(@PathVariable Long id){
        personaService.eliminarPersona(id);
    }
    
    
}
