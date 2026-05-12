public class Estudiante extends Persona {
    private String carrera;
    private int semestre;

    public Estudiante(String nombre, int edad, String curp, String carrera, int semestre) {
        super(nombre, edad, curp);
        this.carrera = carrera;
        this.semestre = semestre;
    }

    public void mostrarDatosEstudiante() {
        System.out.println("=== ESTUDIANTE ===");
        mostrarDatos();
        System.out.println("Carrera: " + carrera);
        System.out.println("Semestre: " + semestre);
    }

    // Getters
    public String getCarrera()  { return carrera; }
    public int getSemestre()    { return semestre; }
}