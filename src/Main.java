import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Main { public static void main(String[] args) {
    Seance_CRUD scrud=new Seance_CRUD();
    Scanner sc=new Scanner(System.in);
    while (true){
        System.out.println("CRUD SEANCE");
        System.out.println("1-ajouter une seance ");
        System.out.println("2-afficher seance par id");
        System.out.println("3-afficher tous les seances ");
        System.out.println("4-modifier une seance ");
        System.out.println("5-supprimer une  seance ");
        System.out.println("6-Quitter ");
        System.out.println("entre votre choix :");
        int choix=sc.nextInt();
        sc.nextLine();
        switch (choix){
            case 1:
             System.out.println("horaire :");
             int h=sc.nextInt();
             sc.nextLine();
             System.out.println("salle :");
             String salle=sc.nextLine();
                System.out.println("capacite maximale :");
                double cap=sc.nextDouble();
                System.out.println("id de film :");
                int idfilm=sc.nextInt();
                scrud.ajouterSeance(new Seance(h,salle,cap,idfilm));break;
            case 2:
                System.out.println("id de seance :");
                Seance s=scrud.afficherseanceparID(sc.nextInt());
                System.out.println(s != null ?
                        s.getId() + " - " + s.getHorraire()+ " - " +s.getSalle()+ " - " +s.getCapacite_max() :
                        "Séance introuvable");break;
            case 3:
                scrud.afficher_tous_les_seance().forEach(sn->System.out.println(sn.getId()
                        +" "+sn.getHorraire()+" "+
                        sn.getSalle()+" "+sn.getCapacite_max()));break;
            case 4:
                System.out.println("donner  l id de seance a modifier :");
                int id=sc.nextInt();
                sc.nextLine();
                System.out.println("noveau horaire :");
                int hor=sc.nextInt();
                sc.nextLine();
                System.out.println("novelle salle :");
                String sall=sc.nextLine();
                System.out.println("noveau capacite :");
                double capa=sc.nextDouble();
                System.out.println("noveau film :");
                int id_film=sc.nextInt();
                scrud.modifierseance(new Seance(id,hor,sall,capa,id_film));break;
            case 5:
                System.out.println("id de seance que vous souaiter supprimer :");
                scrud.suprimmerseance(sc.nextInt());break;
            case 6:
                System.out.println("fiin ");return;



        }
    }



}

}