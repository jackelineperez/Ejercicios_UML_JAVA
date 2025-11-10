package Ejercicio2_Zoologico;

public class Elefante extends Mamifero {
    public Elefante(String sexo, String nombre) {
        super("elefante", sexo, nombre);
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " trompetea con fuerza.");
    }
}
