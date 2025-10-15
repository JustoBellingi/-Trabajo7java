/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica7;

class Animal {
    public void hacerSonido() {
        System.out.println("El animal hace un sonido.");
    }

    public void describirAnimal() {
        System.out.println("Soy un animal.");
    }
}

class Vaca extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("Moooo Moooo");
    }

    @Override
    public void describirAnimal() {
        System.out.println("Soy una Vaca.");
    }
}

class Gato extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("Miauuuu");
    }

    @Override
    public void describirAnimal() {
        System.out.println("Soy un Gato.");
    }
}

class Perro extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("Guau Guau");
    }

    @Override
    public void describirAnimal() {
        System.out.println("Soy un Perro.");
    }
}

public class ej4p7 {
    public static void main(String[] args) {
        Animal[] animales = { new Perro(), new Gato(), new Vaca() };

        for (Animal a : animales) {
            a.describirAnimal();
            a.hacerSonido();
        }
    }
}
