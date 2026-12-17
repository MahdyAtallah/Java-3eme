package tn.esprit.main;

import tn.esprit.entities.Departement;
import tn.esprit.services.DepartementHashSet;

public class Main {
    public static void main(String[] args) {
        DepartementHashSet ds = new DepartementHashSet();

        Departement d1 = new Departement(3, "IT", 25);
        Departement d2 = new Departement(1, "HR", 10);
        Departement d3 = new Departement(2, "Finance", 15);
        Departement d4 = new Departement(4, "IT", 12);
        Departement dDup = new Departement(3, "IT", 25);

        System.out.println("Add departments");
        ds.ajouterDepartement(d1);
        ds.ajouterDepartement(d2);
        ds.ajouterDepartement(d3);
        ds.ajouterDepartement(d4);
        ds.ajouterDepartement(dDup);

        System.out.println("\nAll departments");
        ds.afficherDepartements();

        System.out.println("\nSearch");
        System.out.println("Search Finance: " + ds.rechercherDepartement("Finance"));
        System.out.println("Search d2: " + ds.rechercherDepartement(d2));

        System.out.println("\nSort by id");
        ds.trierDepartementsParId();

        System.out.println("\nSort by name and count");
        ds.trierDepartementsParNomEtNombreEmployes();

        System.out.println("\nDelete d2");
        ds.supprimerDepartement(d2);
        ds.afficherDepartements();
    }
}
