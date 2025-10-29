package preentrega1;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Pre-Entrega 1 - Java ===");

        PersonaService service = new PersonaService();

        service.agregar(new Persona("Ana", 22, 1.64f));
        service.agregar(new Persona("Bruno", 31, 1.78f));
        service.agregar(new Persona("Camila", 27, 1.55f));

        System.out.println("\nListado de personas:");
        for (Persona p : service.listar()) {
            System.out.println(" - " + p);
        }

        float promedio = service.promedioAltura();
        System.out.println("\nPromedio de altura (m): " + String.format("%.2f", promedio));

        float alturaEnCm = 172f;
        float alturaEnM = PersonaService.cmAmetros(alturaEnCm);
        System.out.println("Conversión: " + alturaEnCm + " cm = " + String.format("%.2f", alturaEnM) + " m");

        System.out.println("\nFin de la ejecución. ✅");
    }
}
