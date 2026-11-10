import java.util.Comparator;

public class ComparateurDepartementGradeNom implements Comparator<Employe> {
    @Override
    public int compare(Employe e1, Employe e2) {
        int r = e1.getNomDepartement().compareTo(e2.getNomDepartement());
        if (r != 0) {
            return r;                                   // départements différents : c'est réglé
        }
        r = Integer.compare(e1.getGrade(), e2.getGrade());
        if (r != 0) {
            return r;                                   // même département, grades différents
        }
        return e1.getNom().compareTo(e2.getNom());      // même département et même grade : on compare les noms
    }
}