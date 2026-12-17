package tn.esprit.services;

import tn.esprit.entities.Departement;
import tn.esprit.entities.Employe;
import tn.esprit.interfaces.IAffectation;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class AffectationHashMap implements IAffectation {
    private final Map<Employe, Departement> affMap = new HashMap<>();

    @Override
    public void ajouterEmployeDepartement(Employe emp, Departement dept) {
        affMap.put(emp, dept);
    }

    @Override
    public void afficherEmployesEtDepartements() {
        if (affMap.isEmpty()) {
            System.out.println("No affectations found.");
            return;
        }
        for (Map.Entry<Employe, Departement> ent : affMap.entrySet()) {
            System.out.println(ent.getKey() + " -> " + ent.getValue());
        }
    }

    @Override
    public void supprimerEmploye(Employe emp) {
        affMap.remove(emp);
    }

    @Override
    public void supprimerEmployeEtDepartement(Employe emp, Departement dept) {
        affMap.remove(emp, dept);
    }

    @Override
    public void afficherEmployes() {
        for (Employe emp : affMap.keySet()) {
            System.out.println(emp);
        }
    }

    @Override
    public void afficherDepartements() {
        for (Departement dept : affMap.values()) {
            System.out.println(dept);
        }
    }

    @Override
    public boolean rechercherEmploye(Employe emp) {
        return affMap.containsKey(emp);
    }

    @Override
    public boolean rechercherDepartement(Departement dept) {
        return affMap.containsValue(dept);
    }

    @Override
    public TreeMap<Employe, Departement> trierMap() {
        return new TreeMap<>(affMap);
    }
}
