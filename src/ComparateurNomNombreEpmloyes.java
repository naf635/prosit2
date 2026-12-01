
    import java.util.Comparator;

    public class ComparateurNomNombreEpmloyes implements Comparator<Departement> {
        @Override
        public int compare(Departement d1, Departement d2) {
            int r = d1.getNomDepartement().compareTo(d2.getNomDepartement());   // String : compareTo
            if (r != 0) {
                return r;                                                       // noms différents : c'est réglé
            }
            return Integer.compare(d1.getNombreEmployes(), d2.getNombreEmployes());   // int : Integer.compare
        }
    }

