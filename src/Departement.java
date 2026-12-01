public class Departement implements Comparable<Departement> {
    private int id;
    private String nomDepartement;
    private int nombreEmployes;

    public Departement() {
    }

    public Departement(int id, String nomDepartement, int nombreEmployes) {
        this.id = id;
        this.nomDepartement = nomDepartement;
        this.nombreEmployes = nombreEmployes;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNomDepartement() { return nomDepartement; }
    public void setNomDepartement(String nomDepartement) { this.nomDepartement = nomDepartement; }

    public int getNombreEmployes() { return nombreEmployes; }
    public void setNombreEmployes(int nombreEmployes) { this.nombreEmployes = nombreEmployes; }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Departement d) {
            return id == d.id && nomDepartement.equals(d.nomDepartement);
        }
        return false;
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + id;
        result = 31 * result + nomDepartement.hashCode();
        return result;
    }

    @Override
    public int compareTo(Departement d) {
        return Integer.compare(this.id, d.id);
    }

    @Override
    public String toString() {
        return "Departement [id=" + id + ", nom=" + nomDepartement + ", employes=" + nombreEmployes + "]";
    }
}