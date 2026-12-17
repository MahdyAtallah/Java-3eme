package tn.esprit.interfaces;

import tn.esprit.entities.Departement;
import tn.esprit.entities.Employe;

import java.util.TreeMap;

public interface IAffectation {
    void ajouterEmployeDepartement(Employe emp, Departement dept);
    void afficherEmployesEtDepartements();
    void supprimerEmploye(Employe emp);
    void supprimerEmployeEtDepartement(Employe emp, Departement dept);
    void afficherEmployes();
    void afficherDepartements();
    boolean rechercherEmploye(Employe emp);
    boolean rechercherDepartement(Departement dept);
    TreeMap<Employe, Departement> trierMap();
}
