public class BuscadorPersona {

    public static Persona buscar(Persona[] personas, String nombre) {
        for (Persona p : personas) {
            if (p.getName().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;
    }

    public static Persona buscar(Persona[] personas) {
        for (Persona p : personas) {
            int edad = p.getAge();
            if (edad > 25 && edad % 2 != 0) {
                return p;
            }
        }
        return null;
    }

    public static Persona buscar(Persona[] personas, int valorNombre) {
        for (Persona p : personas) {
            int suma = 0;
            for (char c : p.getName().toCharArray()) {
                suma += (int) c;
            }
            if (suma == valorNombre) {
                return p;
            }
        }
        return null;
    }
}