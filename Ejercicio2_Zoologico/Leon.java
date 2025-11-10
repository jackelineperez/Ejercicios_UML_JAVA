package Ejercicio2_Zoologico;

public class Leon extends Mamifero {
    public Leon(String sexo, String nombre) {
        super("leon", sexo, nombre);
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " ruge ferozmente.");
    }
}
