import java.util.Scanner;

public class Produit {

    static Scanner sc = new Scanner(System.in);
    static final int MAX = 100;
    static int[]    code        = new int[MAX];
    static double[] prix        = new double[MAX];
    static double[] qts_stock   = new double[MAX];
    static String[] description = new String[MAX];


    static int      n           = 0;


    // ── main : boucle principale ─────────────────────────────────────
    public static void main(String[] args) {
        int choix;
        do {
            afficherMenu();
            choix = lireChoix();
            switch (choix) {
                case 1: ajouterProduit();    break;
                case 2: listerProduits();    break;
                case 3: trierParPrix();      break;
                case 4: rechercherProduit(); break;
                case 5: System.out.println("Au revoir"); break;
                default: System.out.println("Choix invalide");
            }
        } while (choix != 5);
        sc.close();
    }

    // ── 1. Afficher le menu ──────────────────────────────────────────
    static void afficherMenu() {
        System.out.println("\n1-Ajouter");
        System.out.println("2-Lister");
        System.out.println("3-Afficher par prix croissant");
        System.out.println("4-Rechercher un produit");
        System.out.println("5-Quitter");
        System.out.print("Choix : ");
    }

    // ── 2. Lire le choix (protégé contre les saisies invalides) ──────
    static int lireChoix() {
        try {
            int choix = sc.nextInt();
            sc.nextLine();
            return choix;
        } catch (Exception e) {
            sc.nextLine();
            System.out.println("Veuillez saisir un nombre.");
            return -1;
        }
    }

    // ── 3. Ajouter un produit ────────────────────────────────────────
    static void ajouterProduit() {
        if (n >= MAX) {
            System.out.println("Stock plein (100 produits max).");
            return;
        }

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
        System.out.println("Produit ajouté avec succès.");
    }

    // ── 4. Lister tous les produits ──────────────────────────────────
    static void listerProduits() {
        if (n == 0) { System.out.println("Aucun produit enregistré."); return; }
        System.out.println("====== Liste des Produits ======");
        for (int i = 0; i < n; i++) afficherProduit(i);
    }

    // ── 5. Afficher un produit par index ─────────────────────────────
    static void afficherProduit(int i) {
        System.out.println("-------------------");
        System.out.println("Code        : " + code[i]);
        System.out.println("Libelle     : " + libelle[i]);
        System.out.println("Prix        : " + prix[i]);
        System.out.println("Qts_stock   : " + qts_stock[i]);
        System.out.println("Description : " + description[i]);
        System.out.println("-------------------");
    }

    // ── 6. Trier par prix croissant ──────────────────────────────────
    static void trierParPrix() {
        if (n == 0) { System.out.println("Aucun produit à trier."); return; }
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (prix[i] > prix[j]) {
                    // échanger prix
                    double tp = prix[i];      prix[i] = prix[j];      prix[j] = tp;
                    // échanger code
                    int    tc = code[i];      code[i] = code[j];      code[j] = tc;
                    // échanger libelle
                    String tl = libelle[i];    libelle[i] = libelle[j]; libelle[j] = tl;
                    // échanger qts_stock
                    double tq = qts_stock[i]; qts_stock[i] = qts_stock[j]; qts_stock[j] = tq;
                    // échanger description
                    String td = description[i]; description[i] = description[j]; description[j] = td;
                }
            }
        }
        System.out.println("Tri effectué. Produits par prix croissant :");
        for (int i = 0; i < n; i++) afficherProduit(i);
    }

    // ── 7. Rechercher un produit par code ────────────────────────────
    static void rechercherProduit() {
        System.out.print("Entrer le code à chercher : ");
        int recherche = sc.nextInt();
        sc.nextLine();

        boolean trouve = false;
        for (int i = 0; i < n; i++) {
            if (code[i] == recherche) {
                System.out.println("Produit trouvé :");
                afficherProduit(i);
                trouve = true;
            }
        }
        if (!trouve) System.out.println("Produit non trouvé.");
    }
}