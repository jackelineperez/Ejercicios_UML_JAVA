package Ejercicio2_Zoologico;

public class Mamifero extends Animal {
    public Mamifero(String tipo, String sexo, String nombre) {
        super(tipo, sexo, nombre);
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " hace un sonido de mamífero.");
    }
}
