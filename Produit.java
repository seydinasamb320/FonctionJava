import java.util.Scanner;

public class Produit {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] code = new int[100];
        String[] libelle = new String[100];
        double[] prix = new double[100];
        double[] qts_stock = new double[100];
        String[] description = new String[100];

        int choix;
        int n = 0;

        do {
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
                    System.out.print("Code : ");
                    code[n] = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Libelle : ");
                    libelle[n] = sc.nextLine();

                    System.out.print("Prix : ");
                     prix[n] = sc.nextDouble();

                    System.out.print("Qts_stock : ");
                    qts_stock[n] = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Description : ");
                    description[n] = sc.nextLine();

                    n++;
                    break;

                case 2:
                    System.out.println("====== Liste des Produits ======");

                    for (int i = 0; i < n; i++) {
                        System.out.println("-------------------");
                        System.out.println("Code : " + code[i]);
                        System.out.println("Libelle : " + libelle[i]);
                        System.out.println("Prix : " + prix[i]);
                        System.out.println("Qts_stock : " + qts_stock[i]);
                        System.out.println("Description : " + description[i]);
                        System.out.println("-------------------");
                    }
                    break;

                case 3:
                    System.out.println("========Les prix Croissant=========");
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
                     System.out.println("Les produits sont: ");
                       for (int i = 0; i < n; i++) {
                        System.out.println("code : " + code[i]);
                        System.out.println("libelle : " + libelle[i]);
                        System.out.println("prix : " + prix[i]);
                        System.out.println("Qts_stock : " + qts_stock[i]);
                        System.out.println("Description : " + description[i]);

                    }
                    break;

                 case 4:
                    System.out.print("Entrer le code a chercher : ");
                    int recherche = sc.nextInt();
                    sc.nextLine();

                    boolean trouve = false;

                    for (int i = 0; i < n; i++) {
                        if (code[i] == recherche) {
                            System.out.println("Produit trouve : ");
                            System.out.println("libelle : " + libelle[i]);
                            System.out.println("prix : " + prix[i]);
                            System.out.println("Qts_stock : " + qts_stock[i]);
                            System.out.println("Description : " + description[i]);
                            trouve = true;
                        }
                    }

                    if (!trouve) {
                        System.out.println("Produit non trouve");
                    }
                    break;

                  
                case 5:
                    System.out.println("Au revoir ");
                    break;

                default:
                    System.out.println("Choix invalide ");
            }

        } while (choix != 5);

        sc.close();
    }
}