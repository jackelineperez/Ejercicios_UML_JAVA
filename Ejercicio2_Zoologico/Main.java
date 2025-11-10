
package Ejercicio2_Zoologico;

public class Main {
    public static void main(String[] args) {
        Animal leon = new Leon("macho", "Simba");
        Animal elefante = new Elefante("hembra", "Dumbo");
        Animal cocodrilo = new Cocodrilo("macho", "Croco");
        Animal iguana = new Iguana("hembra", "Iggy");

        Animal[] animales = {leon, elefante, cocodrilo, iguana};

        for (Animal animal : animales) {
            System.out.println("-----");
            System.out.println(animal);
            animal.hacerSonido();
            animal.comer();
            animal.dormir();
        }
    }
}

