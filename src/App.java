public class App {
        public static void main(String[] args) {
        Persona[] personas = new Persona[] {
            new Persona("Ana", 25),
            new Persona("Luis", 30),
            new Persona("Maria", 28),
            new Persona("Carlos", 35),
            new Persona("Sofia", 22),
            new Persona("Jorge", 27),
            new Persona("Lucia", 24),
        };

        System.out.println("Estudiante: David Banegas");

        Persona resultado1 = BuscadorPersona.buscar(personas, "Juan");
        System.out.println(resultado1 != null ? resultado1 : "No se encontró ninguna persona con ese nombre.");

        Persona resultado2 = BuscadorPersona.buscar(personas);
        System.out.println(resultado2 != null ? resultado2 : "No hay persona con edad impar mayor a 25.");

        int valorBuscado = 498; 
        Persona resultado3 = BuscadorPersona.buscar(personas, valorBuscado);
        System.out.println(resultado3 != null ? resultado3 : "No hay persona con ese valor de nombre.");
    }
}
