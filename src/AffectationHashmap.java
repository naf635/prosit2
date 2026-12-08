import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class AffectationHashmap {
   private Map<Employe, Departement> map = new HashMap<>();
    public void ajouterEmployeDepartement(Employe e, Departement d){
        map.putIfAbsent(e, d);
    }
    public void afficherEmployesEtDepartements(){
        for(Map.Entry<Employe, Departement> e: map.entrySet()){
            System.out.println(e.getKey()+":"+e.getValue());
        }

    }
    public void supprimerEmploye(Employe e){
        map.remove(e);
    }
    public void supprimerEmployeEtDepartement(Employe e, Departement d) {
        if (d.equals(map.get(e))) {
            map.remove(e);
        }
    }
    public void afficherEmployes() {
        for (Employe e : map.keySet()) {
            System.out.println(e);
        }
    }
    public void afficherDepartements() {
        for (Departement d : map.values()) {
            System.out.println(d);
        }
    }
    public boolean rechercherEmploye(Employe e) {
        return map.containsKey(e);       // cherche parmi les CLÉS
    }

    public boolean rechercherDepartement(Departement d) {
        return map.containsValue(d);     // cherche parmi les VALEURS
    }
    public TreeMap<Employe, Departement> trierMap() {
        return new TreeMap<>(map);
    }
}

