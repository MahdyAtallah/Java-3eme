package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.Animal;
import tn.esprit.gestionzoo.entities.Dolphin;
import tn.esprit.gestionzoo.entities.Penguin;
import tn.esprit.gestionzoo.entities.Terrestrial;
import tn.esprit.gestionzoo.entities.Zoo;
import tn.esprit.gestionzoo.exceptions.InvalidAgeException;
import tn.esprit.gestionzoo.exceptions.ZooFullException;

public class Main {
    public static void main(String[] args) {
        Zoo zoo = new Zoo("EspritZoo", "Tunis");

        Animal animl1 = new Animal("Felidae", "Lion", 5, true);
        Animal animl2 = new Animal("Reptilia", "Snake", -3, false);
        Animal animl3 = new Animal("Primates", "Monkey", 3, true);
        Animal animl4 = new Animal("Aves", "Parrot", 2, false);
        Animal animl5 = new Animal("Elephantidae", "Elephant", 8, true);

        Animal[] arr = {animl1, animl2, animl3, animl4, animl5};

        System.out.println("Test exceptions, max cages: " + zoo.getNbrCages());
        for (Animal a : arr) {
            try {
                zoo.addAnimal(a);
            } catch (InvalidAgeException ex) {
                System.out.println("Age error: " + ex.getMessage());
            } catch (ZooFullException ex) {
                System.out.println("Full error: " + ex.getMessage());
            } finally {
                System.out.println("Total: " + zoo.getNbrAnimals());
            }
        }

        System.out.println("\nZoo animals");
        zoo.displayAnimals();

        System.out.println("\nAquatic test");
        Terrestrial terr = new Terrestrial("Canidae", "Dog", 4, true, 4);
        Dolphin dolph1 = new Dolphin("Delphinidae", "Flipper", 6, true, "Ocean", 25.5f);
        Penguin peng1 = new Penguin("Spheniscidae", "Pingo", 2, false, "Antarctica", 15.0f);
        System.out.println(terr);
        zoo.addAquaticAnimal(dolph1);
        zoo.addAquaticAnimal(peng1);
        zoo.displayAquaticsSwim();
        System.out.println("Max depth: " + zoo.maxPenguinSwimmingDepth());
        zoo.displayNumberOfAquaticsByType();
    }
}
