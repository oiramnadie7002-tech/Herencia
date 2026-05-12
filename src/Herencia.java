public class Herencia {
    public static void main(String[] args) {

        // Objeto Estudiante
        Estudiante estudiante = new Estudiante(
            "Ana Lopez", 20, "AALP030201", "Sistemas", 4
        );

        // Objeto Docente
        Docente docente = new Docente(
            "Carlos Perez", 40, "CAPE850101", "Programacion", 12000
        );

        // Objeto Administrativo
        Administrativo administrativo = new Administrativo(
            "Laura Gomez", 35, "LAGO890212", "Recursos Humanos", "Coordinadora"
        );

        // Mostrar informaciÃ³n de cada objeto
        estudiante.mostrarDatosEstudiante();
        System.out.println();

        docente.mostrarDatosDocente();
        System.out.println();

        administrativo.mostrarDatosAdministrativo();
    }
}