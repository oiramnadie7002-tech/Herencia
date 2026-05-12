public class Persona {
    private String nombre;
    private int edad;
    private String curp;

    public Persona(String nombre, int edad, String curp) {
        this.nombre = nombre;
        this.edad = edad;
        this.curp = curp;
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("CURP: " + curp);
    }

    // Getters
    public String getNombre() { return nombre; }
    public int getEdad()      { return edad; }
    public String getCurp()   { return curp; }
}