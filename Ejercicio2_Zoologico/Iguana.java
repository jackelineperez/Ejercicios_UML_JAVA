package Ejercicio2_Zoologico;

public class Iguana extends Reptil {
    public Iguana(String sexo, String nombre) {
        super("iguana", sexo, nombre);
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " hace un sonido suave y rasposo.");
    }
}
