package tn.esprit.main;

import tn.esprit.entities.Employe;
import tn.esprit.services.SocieteArrayList;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        SocieteArrayList soc = new SocieteArrayList();

        Employe emp1 = new Employe(3, "BenAli", "Sami", "IT", 2);
        Employe emp2 = new Employe(1, "Trabelsi", "Nour", "HR", 1);
        Employe emp3 = new Employe(4, "Khelifi", "Amine", "IT", 1);
        Employe emp4 = new Employe(2, "Mansouri", "Lina", "Finance", 3);
        Employe emp5 = new Employe(5, "Ayari", "Yassine", "IT", 1);

        soc.ajouterEmploye(emp1);
        soc.ajouterEmploye(emp2);
        soc.ajouterEmploye(emp3);
        soc.ajouterEmploye(emp4);
        soc.ajouterEmploye(emp5);

        System.out.println("List");
        soc.displayEmploye();

        System.out.println("\nSearch");
        System.out.println("Search Trabelsi: " + soc.rechercherEmploye("Trabelsi"));
        System.out.println("Search emp3: " + soc.rechercherEmploye(emp3));

        System.out.println("\nSort by id");
        soc.trierEmployeParId();
        soc.displayEmploye();

        System.out.println("\nSort by dept, grade, nom");
        soc.trierEmployeParNomDepartementEtGrade();
        soc.displayEmploye();

        System.out.println("\nSearch dept IT");
        List<Employe> itLst = soc.rechercherParDepartement("IT");
        for (Employe emp : itLst) {
            System.out.println(emp);
        }

        System.out.println("\nDelete emp2");
        soc.supprimerEmploye(emp2);
        soc.displayEmploye();
    }
}
