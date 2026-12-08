import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

            SocieteArrayList s = new SocieteArrayList();
            s.ajouterEmploye(new Employe(3, "Ben", "IT", "B",4));
            s.ajouterEmploye(new Employe(1, "Zied", "RH", "A",4));
            s.ajouterEmploye(new Employe(2, "Amine", "IT", "A",5));
            s.ajouterEmploye(new Employe(4, "Sara", "IT", "A",5));
          Employe e1 =new Employe(3, "Ben", "IT", "B",4);
            System.out.println("--- tri par id");
            s.trierEmployeParId();
            s.displayEmploye();

            System.out.println("--- tri departement, grade, nom");
            s.trierEmployeParNomDépartementEtGrade();
            s.displayEmploye();

            System.out.println("--- departement IT");
            List<Employe> et = s.rechercherParDepartement("IT");
            for (Employe e : et) {
                    System.out.println(e);


           }
            DepartementHashSet dh = new DepartementHashSet();
            dh.ajouterDepartement(new Departement(3, "IT", 20));
            dh.ajouterDepartement(new Departement(1, "RH", 5));
            dh.ajouterDepartement(new Departement(2, "IT", 8));
            dh.ajouterDepartement(new Departement(1, "RH", 99));   // doublon : même id et même nom
            Departement dh2 = new Departement(2,"menzah",5);
            dh.afficherDepartements();
            dh.trierDepartementsParId();
            dh.trierDepartementsParNomEtNombreEmployes();
            Departement d=new Departement(1,"tunis",6);
            System.out.println(dh.rechercherDepartement("IT"));
            System.out.println(dh.rechercherDepartement(new Departement(1, "RH", 0)));
            AffectationHashmap m=new AffectationHashmap();
            m.ajouterEmployeDepartement(e1,dh2);
            m.ajouterEmployeDepartement(e1,d);
            m.afficherEmployesEtDepartements();

}}