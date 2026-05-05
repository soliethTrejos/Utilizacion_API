package ni.edu.uam.ejemplo_api.Controlador;



import ni.edu.uam.ejemplo_api.Model.Persona;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/personas")
public class PersonaController {

    /*Decir si es mayor o menor la persona*/
    @PostMapping
    public Map<String, String> validacionEdad(@RequestBody Persona persona) {
        Map<String, String> respuesta = new HashMap<>();

        respuesta.put("Nombre", persona.getNombre());
        if (persona.getEdad() >= 18) {
            respuesta.put("mensaje", "Es edad es mayor a 18");
        } else {
            respuesta.put("mensaje", "Es menor de edad");
        }

        return respuesta;
    }
}
