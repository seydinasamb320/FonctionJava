import java.util.Scanner;

public class ProdFunct{

    static Scanner sc = new Scanner(System.in);

    static int[] code = new int[100];
    static String[] libelle = new String[100];
    static double[] prix = new double[100];
    static double[] qts_stock = new double[100];
    static String[] description = new String[100];

    static int n = 0;

    public static void main(String[] args) {
        int choix;

        do {
            System.out.println("======MENU======");
            System.out.println("1-Ajouter");
            System.out.println("2-Lister");
            System.out.println("3-Afficher par prix croissant");
            System.out.println("4-Rechercher un produit");
            System.out.println("5-Quitter");

            System.out.print("Choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:
                    ajouterProduit();
                    break;

                case 2:
                    listerProduits();
                    break;

                case 3:
                    afficherParPrixCroissant();
                    break;

                case 4:
                    rechercherProduit();
                    break;

                case 5:
                    System.out.println("Au revoir");
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 5);

        sc.close();
    }
    static void ajouterProduit() {
        System.out.print("Code : ");
        code[n] = sc.nextInt();
        sc.nextLine();

        System.out.print("Libelle : ");
        libelle[n] = sc.nextLine();

        System.out.print("Prix : ");
        prix[n] = sc.nextDouble();

        System.out.print("Quantité en stock : ");
        qts_stock[n] = sc.nextDouble();
        sc.nextLine();

        System.out.print("Description : ");
        description[n] = sc.nextLine();

        n++;
    }


    static void listerProduits() {
        for (int i = 0; i < n; i++) {
            System.out.println("-------------------------------");
            System.out.println("Code        : " + code[i]);
            System.out.println("Libelle     : " + libelle[i]);
            System.out.println("Prix        : " + prix[i]);
            System.out.println("Qts_stock   : " + qts_stock[i]);
            System.out.println("Description : " + description[i]);
            System.out.println("-------------------------------");
        }
    }
    static void afficherParPrixCroissant() {
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (prix[i] > prix[j]) {

                    double tempPrix = prix[i];
                    prix[i] = prix[j];
                    prix[j] = tempPrix;

                    int tempCode = code[i];
                    code[i] = code[j];
                    code[j] = tempCode;

                    String tempLib = libelle[i];
                    libelle[i] = libelle[j];
                    libelle[j] = tempLib;

                    double tempQts = qts_stock[i];
                    qts_stock[i] = qts_stock[j];
                    qts_stock[j] = tempQts;

                    String tempDesc = description[i];
                    description[i] = description[j];
                    description[j] = tempDesc;
                }
            }
        }

        System.out.println("Tri effectue");
         
    }
    static void rechercherProduit() {
        System.out.print("Entrer le code : ");
        int recherche = sc.nextInt();

        boolean trouve = false;

        for (int i = 0; i < n; i++) {
            if (code[i] == recherche) {
                System.out.println("Trouvé : ");
                System.out.println("-------------------------------");
                System.out.println("Code        : " + code[i]);
                System.out.println("Libelle     : " + libelle[i]);
                System.out.println("Prix        : " + prix[i]);
                System.out.println("Qts_stock   : " + qts_stock[i]);
                System.out.println("Description : " + description[i]);
                System.out.println("-------------------------------");
                trouve = true;
            }
        }

        if (!trouve) {
            System.out.println("Produit non trouve");
        }
    }
}
