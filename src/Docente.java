public class Docente extends Persona {
    private String materia;
    private double sueldo;

    public Docente(String nombre, int edad, String curp, String materia, double sueldo) {
        super(nombre, edad, curp);
        this.materia = materia;
        this.sueldo = sueldo;
    }

    public void mostrarDatosDocente() {
        System.out.println("=== DOCENTE ===");
        mostrarDatos();
        System.out.println("Materia: " + materia);
        System.out.println("Sueldo: " + (int) sueldo);
    }

    // Getters
    public String getMateria() { return materia; }
    public double getSueldo()  { return sueldo; }
}