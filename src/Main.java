public class Main {
    public static void main(String[] args) {
        Direccion direccion = new Direccion("Av. Principal 123", "Bogotá");
        Persona persona = new Persona("Paula", 30, direccion);

        persona.mostrarInfo();
    }
}