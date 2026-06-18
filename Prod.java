import java.util.Scanner;

public class Prod{
    static Scanner sc= new Scanner(System.in);

    static int max=100;
    int [] code = new int[max];
    String [] libelle = new String[max];
    double [] prix = new double[max];
    double [] qts_stock = new double[max];
    String [] descript = new String[max];

    static int n=0;

    do{
        int choix;
        choix=sc.nextInt();
        sc.nextLine();

        System.out.println("1-Ajouter");
        System.out.println("2-Lister");
        System.out.println("3-Afficher par prix croissant");
        System.out.println("4_Rechercher un produit");
        System.out.println("5-Quitter");

        switch (choix) {
            case 1:
                AjouterProduit();
                
                break;
            default:
                throw new AssertionError();
        }
        
    }while(choix !=5);
   
}