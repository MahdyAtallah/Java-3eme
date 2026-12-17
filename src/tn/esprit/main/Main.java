package tn.esprit.main;

import tn.esprit.entities.Departement;
import tn.esprit.entities.Employe;
import tn.esprit.services.AffectationHashMap;

import java.util.Map;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        AffectationHashMap aff = new AffectationHashMap();

        Employe emp1 = new Employe(3, "BenAli", "Sami", "IT", 2);
        Employe emp2 = new Employe(1, "Trabelsi", "Nour", "HR", 1);
        Employe emp3 = new Employe(2, "Khelifi", "Amine", "Finance", 3);

        Departement d1 = new Departement(10, "IT", 25);
        Departement d2 = new Departement(20, "HR", 10);
        Departement d3 = new Departement(30, "Finance", 15);

        aff.ajouterEmployeDepartement(emp1, d1);
        aff.ajouterEmployeDepartement(emp2, d2);
        aff.ajouterEmployeDepartement(emp3, d3);

        System.out.println("All pairs");
        aff.afficherEmployesEtDepartements();

        System.out.println("\nMove emp1 to d2");
        aff.ajouterEmployeDepartement(emp1, d2);
        aff.afficherEmployesEtDepartements();

        System.out.println("\nEmployees");
        aff.afficherEmployes();

        System.out.println("\nDepartments");
        aff.afficherDepartements();

        System.out.println("\nSearch");
        System.out.println("Has emp2: " + aff.rechercherEmploye(emp2));
        System.out.println("Has d1: " + aff.rechercherDepartement(d1));
        System.out.println("Has d3: " + aff.rechercherDepartement(d3));

        System.out.println("\nSorted map");
        TreeMap<Employe, Departement> sorted = aff.trierMap();
        for (Map.Entry<Employe, Departement> ent : sorted.entrySet()) {
            System.out.println(ent.getKey() + " -> " + ent.getValue());
        }

        System.out.println("\nRemove pair emp1, d1");
        aff.supprimerEmployeEtDepartement(emp1, d1);
        aff.afficherEmployesEtDepartements();

        System.out.println("\nRemove pair emp1, d2");
        aff.supprimerEmployeEtDepartement(emp1, d2);
        aff.afficherEmployesEtDepartements();

        System.out.println("\nRemove emp2");
        aff.supprimerEmploye(emp2);
        aff.afficherEmployesEtDepartements();
    }
}
