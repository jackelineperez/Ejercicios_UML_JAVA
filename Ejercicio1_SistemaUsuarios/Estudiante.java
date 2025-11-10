package Ejercicio1_SistemaUsuarios;

public class Estudiante extends Usuario {
    private String horarioClases;
    private String grupo;

    public Estudiante(String nombre, int id, String password) {
        super(nombre, id, password);
    }

    public void setHorarioClases(String horarioClases) {
        this.horarioClases = horarioClases;
    }

    public String getHorarioClases() {
        return horarioClases;
    }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }

    public String getGrupo() {
        return grupo;
    }

    public void subirTrabajos() {
        System.out.println("Estudiante " + getNombre() + " subiendo trabajos...");
    }

    public void actualizarInformacion() {
        System.out.println("Estudiante " + getNombre() + " actualizando información...");
    }
}
