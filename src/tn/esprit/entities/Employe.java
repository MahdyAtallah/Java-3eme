package tn.esprit.entities;

import java.util.Objects;

public class Employe implements Comparable<Employe> {
    private int id;
    private String nom;
    private String pnom;
    private String dept;
    private int grd;

    public Employe() {
    }

    public Employe(int id, String nom, String pnom, String dept, int grd) {
        this.id = id;
        this.nom = nom;
        this.pnom = pnom;
        this.dept = dept;
        this.grd = grd;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return pnom;
    }

    public void setPrenom(String pnom) {
        this.pnom = pnom;
    }

    public String getNomDepartement() {
        return dept;
    }

    public void setNomDepartement(String dept) {
        this.dept = dept;
    }

    public int getGrade() {
        return grd;
    }

    public void setGrade(int grd) {
        this.grd = grd;
    }

    @Override
    public String toString() {
        return "Employe [id=" + id + ", nom=" + nom + ", prenom=" + pnom + ", dept=" + dept + ", grade=" + grd + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Employe)) {
            return false;
        }
        Employe other = (Employe) obj;
        return id == other.id && Objects.equals(nom, other.nom);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nom);
    }

    @Override
    public int compareTo(Employe other) {
        return Integer.compare(this.id, other.id);
    }
}
