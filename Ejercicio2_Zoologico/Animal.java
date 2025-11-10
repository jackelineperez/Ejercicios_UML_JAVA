package Ejercicio2_Zoologico;

public abstract class Animal {
    private String tipo;
    private String sexo;
    private String nombre;

    public Animal(String tipo, String sexo, String nombre) {
        this.tipo = tipo;
        this.sexo = sexo;
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public String getSexo() {
        return sexo;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract void hacerSonido();

    public void comer() {
        System.out.println(nombre + " está comiendo.");
    }

    public void dormir() {
        System.out.println(nombre + " está durmiendo.");
    }

    @Override
    public String toString() {
        return tipo + " (" + nombre + ", " + sexo + ")";
    }
}
