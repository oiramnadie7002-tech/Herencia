public class Administrativo extends Persona {
    private String area;
    private String puesto;

    public Administrativo(String nombre, int edad, String curp, String area, String puesto) {
        super(nombre, edad, curp);
        this.area = area;
        this.puesto = puesto;
    }

    public void mostrarDatosAdministrativo() {
        System.out.println("=== ADMINISTRATIVO ===");
        mostrarDatos();
        System.out.println("Ãrea: " + area);
        System.out.println("Puesto: " + puesto);
    }

    // Getters
    public String getArea()   { return area; }
    public String getPuesto() { return puesto; }
}