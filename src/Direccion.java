public class Direccion {
    private String calle;
    private String ciudad;

    public Direccion(String calle, String ciudad) {
        this.calle = calle;
        this.ciudad = ciudad;
    }

    public void mostrarDireccion() {
        System.out.println("Calle: " + calle);
        System.out.println("Ciudad: " + ciudad);
    }
}
