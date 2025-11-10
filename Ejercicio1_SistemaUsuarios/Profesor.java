package Ejercicio1_SistemaUsuarios;

public class Profesor extends Usuario {
    private String materiaAsignada;
    private String horarioClases;

    public Profesor(String nombre, int id, String password) {
        super(nombre, id, password);
    }

    public void setMateriaAsignada(String materiaAsignada) {
        this.materiaAsignada = materiaAsignada;
    }

    public String getMateriaAsignada() {
        return materiaAsignada;
    }

    public void setHorarioClases(String horarioClases) {
        this.horarioClases = horarioClases;
    }

    public String getHorarioClases() {
        return horarioClases;
    }

    public void administrarNotas() {
        System.out.println("Profesor " + getNombre() + " administrando notas...");
    }

    public void crearNotas() {
        System.out.println("Profesor " + getNombre() + " creando notas...");
    }

    public void borrarNotas() {
        System.out.println("Profesor " + getNombre() + " borrando notas...");
    }
}
