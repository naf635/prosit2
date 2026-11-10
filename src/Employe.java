public class Employe  implements Comparable<Employe> {
    int id;
    String nom;
    String prenom;
    String nomDepartement;
    int grade;
    public Employe(){}
    public Employe(int id, String nom, String prenom, String nomDepartement, int grade) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.nomDepartement = nomDepartement;
        this.grade = grade;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {this.id = id;}
    public String getNom() {return nom;}
    public void setNom(String nom) {this.nom = nom;}
    public String getPrenom() {return prenom;}
    public void setPrenom(String prenom) {this.prenom = prenom;}
    public String getNomDepartement() {return nomDepartement;}
    public void setNomDepartement(String nomDepartement) {this.nomDepartement = nomDepartement;}
    public int getGrade() {return grade;}
    public void setGrade(int grade) {this.grade = grade;}
    @Override
    public String toString() {
        return "Employe:["+"nom:"+ nom+ "prenom:"+ prenom+"id:"+id+ "nom de département:"+nomDepartement+"grade:"+grade+"]";
    }
    @Override
    public int compareTo(Employe e) {
        return Integer.compare(this.id, e.id);
    }

    // deux employés sont égaux s'ils ont le même id
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Employe e) {
            return id == e.id;
        }
        return false;
    }
    }

