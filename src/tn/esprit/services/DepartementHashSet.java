package tn.esprit.services;

import tn.esprit.entities.Departement;
import tn.esprit.interfaces.IDepartement;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class DepartementHashSet implements IDepartement<Departement> {
    private final Set<Departement> deptSet = new HashSet<>();

    @Override
    public void ajouterDepartement(Departement dept) {
        if (deptSet.add(dept)) {
            System.out.println("Added: " + dept);
        } else {
            System.out.println("Already exists: " + dept);
        }
    }

    @Override
    public boolean rechercherDepartement(String nomDept) {
        for (Departement dept : deptSet) {
            if (dept.getNomDepartement() != null && dept.getNomDepartement().equalsIgnoreCase(nomDept)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherDepartement(Departement dept) {
        return deptSet.contains(dept);
    }

    @Override
    public void supprimerDepartement(Departement dept) {
        if (deptSet.remove(dept)) {
            System.out.println("Removed: " + dept);
        } else {
            System.out.println("Not found: " + dept);
        }
    }

    @Override
    public void afficherDepartements() {
        for (Departement dept : deptSet) {
            System.out.println(dept);
        }
    }

    @Override
    public void trierDepartementsParId() {
        Set<Departement> tree = new TreeSet<>(deptSet);
        for (Departement dept : tree) {
            System.out.println(dept);
        }
    }

    @Override
    public void trierDepartementsParNomEtNombreEmployes() {
        Comparator<Departement> cmp = Comparator
            .comparing(Departement::getNomDepartement, String.CASE_INSENSITIVE_ORDER)
            .thenComparingInt(Departement::getNombreEmployes);
        Set<Departement> tree = new TreeSet<>(cmp);
        tree.addAll(deptSet);
        for (Departement dept : tree) {
            System.out.println(dept);
        }
    }
}
