import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class DepartementHashSet implements IDepartement<Departement> {
    private Set<Departement> departements = new HashSet<>();

    @Override
    public void ajouterDepartement(Departement d) {
        departements.add(d);
    }

    @Override
    public boolean rechercherDepartement(String nomDepartement) {
        Iterator<Departement> it = departements.iterator();    // créé ici, à chaque appel
        while (it.hasNext()) {
            if (it.next().getNomDepartement().equals(nomDepartement)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherDepartement(Departement d) {
        return departements.contains(d);
    }

    @Override
    public void supprimerDepartement(Departement d) {
        departements.remove(d);
    }

    @Override
    public void afficherDepartements() {
        Iterator<Departement> it = departements.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());                      // println, sinon rien ne s'affiche
        }
    }

    @Override
    public void trierDepartementsParId() {
        List<Departement> liste = new ArrayList<>(departements);
        Collections.sort(liste);                                // utilise compareTo de Departement
        for (Departement d : liste) {
            System.out.println(d);
        }
    }

    @Override
    public void trierDepartementsParNomEtNombreEmployes() {
        List<Departement> liste = new ArrayList<>(departements);
        Collections.sort(liste, new ComparateurNomNombreEpmloyes());
        for (Departement d : liste) {
            System.out.println(d);
        }
    }
}