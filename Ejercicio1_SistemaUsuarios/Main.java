package Ejercicio1_SistemaUsuarios;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        Usuario pepito = new Usuario("Juan", 123, "hola");
        pepito.logear();
        pepito.leerNota();

        Administrador admin = new Administrador("Admin", 1, "adminpass");
        admin.logear();
        admin.crearNota();

        Estudiante estudiante = new Estudiante("Maria", 456, "clave123");
        estudiante.logear();
        estudiante.subirTrabajos();
        estudiante.actualizarInformacion();

        Profesor profesor = new Profesor("Carlos", 789, "profpass");
        profesor.logear();
        profesor.crearNotas();
        profesor.borrarNotas();
    }
}
