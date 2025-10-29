package preentrega1;

public class Persona {
    private String nombre;
    private int edad;
    private float alturaMetros;

    public Persona(String nombre, int edad, float alturaMetros) {
        this.nombre = nombre;
        this.edad = edad;
        this.alturaMetros = alturaMetros;
    }

    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public float getAlturaMetros() { return alturaMetros; }

    @Override
    public String toString() {
        return nombre + " (edad: " + edad + ", altura: " + String.format("%.2f", alturaMetros) + " m)";
    }
}
