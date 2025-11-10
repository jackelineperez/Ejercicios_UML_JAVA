package Ejercicio2_Zoologico;

public class Cocodrilo extends Reptil {
    public Cocodrilo(String sexo, String nombre) {
        super("cocodrilo", sexo, nombre);
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " hace un gruñido profundo.");
    }
}
