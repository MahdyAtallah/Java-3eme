package tn.esprit.services;

import tn.esprit.entities.Employe;
import tn.esprit.interfaces.IGestion;
import tn.esprit.interfaces.IRechercheAvancee;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SocieteArrayList implements IGestion<Employe>, IRechercheAvancee<Employe> {
    private final List<Employe> empLst = new ArrayList<>();

    @Override
    public void ajouterEmploye(Employe emp) {
        empLst.add(emp);
    }

    @Override
    public boolean rechercherEmploye(String nom) {
        for (Employe emp : empLst) {
            if (emp.getNom() != null && emp.getNom().equalsIgnoreCase(nom)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherEmploye(Employe emp) {
        return empLst.contains(emp);
    }

    @Override
    public void supprimerEmploye(Employe emp) {
        empLst.remove(emp);
    }

    @Override
    public void displayEmploye() {
        for (Employe emp : empLst) {
            System.out.println(emp);
        }
    }

    @Override
    public void trierEmployeParId() {
        Collections.sort(empLst);
    }

    @Override
    public void trierEmployeParNomDepartementEtGrade() {
        empLst.sort(
            Comparator.comparing(Employe::getNomDepartement, String.CASE_INSENSITIVE_ORDER)
                .thenComparingInt(Employe::getGrade)
                .thenComparing(Employe::getNom, String.CASE_INSENSITIVE_ORDER)
        );
    }

    @Override
    public List<Employe> rechercherParDepartement(String dept) {
        List<Employe> res = new ArrayList<>();
        for (Employe emp : empLst) {
            if (emp.getNomDepartement() != null && emp.getNomDepartement().equalsIgnoreCase(dept)) {
                res.add(emp);
            }
        }
        return res;
    }
}
