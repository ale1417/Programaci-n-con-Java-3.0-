package preentrega1;

import java.util.ArrayList;
import java.util.List;

public class PersonaService {

    private final List<Persona> personas = new ArrayList<>();

    public void agregar(Persona p) {
        personas.add(p);
    }

    public List<Persona> listar() {
        return personas;
    }

    public float promedioAltura() {
        if (personas.isEmpty()) return 0f;
        float suma = 0f;
        for (Persona p : personas) {
            suma += p.getAlturaMetros();
        }
        return suma / personas.size();
    }

    public static float cmAmetros(float cm) {
        return cm / 100f;
    }
}
