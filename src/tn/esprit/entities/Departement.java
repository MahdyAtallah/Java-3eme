package tn.esprit.entities;

import java.util.Objects;

public class Departement implements Comparable<Departement> {
    private int id;
    private String nomDept;
    private int nbrEmp;

    public Departement() {
    }

    public Departement(int id, String nomDept, int nbrEmp) {
        this.id = id;
        this.nomDept = nomDept;
        this.nbrEmp = nbrEmp;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomDepartement() {
        return nomDept;
    }

    public void setNomDepartement(String nomDept) {
        this.nomDept = nomDept;
    }

    public int getNombreEmployes() {
        return nbrEmp;
    }

    public void setNombreEmployes(int nbrEmp) {
        this.nbrEmp = nbrEmp;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Departement)) {
            return false;
        }
        Departement other = (Departement) obj;
        return id == other.id && Objects.equals(nomDept, other.nomDept);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nomDept);
    }

    @Override
    public String toString() {
        return "Departement [id=" + id + ", nom=" + nomDept + ", nbrEmp=" + nbrEmp + "]";
    }

    @Override
    public int compareTo(Departement other) {
        return Integer.compare(this.id, other.id);
    }
}
