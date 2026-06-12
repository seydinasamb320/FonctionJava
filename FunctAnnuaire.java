import java.util.Scanner;

public class FunctAnnuaire {

    static Scanner sc = new Scanner(System.in);
    static final int MAX = 5;
    static String[] noms      = new String[MAX];
    static String[] telephones = new String[MAX];
    static int[]    credits   = new int[MAX];
    static int[]    soldes    = new int[MAX];
    static int      nb        = 0;
    public static void main(String[] args) {

        int choix;

        do {
            afficherMenu();
            choix = lireChoix();

            switch (choix) {
                case 1: ajouterContact(); 
                case 2: listerContacts(); 
                case 3: System.out.println("Au revoir "); 
                default: System.out.println("Choix invalide.");
            }

        } while (choix != 3);

        sc.close();
    }

    static void afficherMenu() {
        System.out.println("\nANNUAIRE");
        System.out.println("1- Ajouter un contact");
        System.out.println("2- Lister les contacts");
        System.out.println("3- Quitter");
        System.out.print("Choix : ");
    }
    static int lireChoix() {
        int choix = sc.nextInt();
        sc.nextLine(); // vider le buffer après nextInt()
        return choix;
    }
    static void ajouterContact() {
        if (nb >= MAX) {
            System.out.println("Annuaire plein");
            return;
        }

        String nom = saisirNom();
        String telephone = saisirTelephone();

        noms[nb]  = nom;
        telephones[nb] = telephone;
        credits[nb] = 0;
        soldes[nb] = 0;
        nb++;

        System.out.println("Contact ajouté avec succès ");
    }
    static String saisirNom() {
        String nom;
        do {
            System.out.print("Nom : ");
            nom = sc.nextLine().trim();
            if (nom.isEmpty()) {
                System.out.println("Le nom ne peut pas être vide");
            }
        } while (nom.isEmpty());
        return nom;
    }
    static String saisirTelephone() {
        String telephone;

        do {
            System.out.print("telephone  : ");
            telephone = sc.nextLine().trim();

            if (!verifierLongueur(telephone)) {
                System.out.println("Erreur longueur");
            } 
            else if (!verifierPrefixe(telephone)) {
                System.out.println("Erreur prEfixe");
            } 
            else if (!verifierUnicite(telephone)) {
                System.out.println("Erreur unicité");
            } 
            else {
                break;
            }

        } while (true);

        return telephone;
    }
    static boolean verifierLongueur(String telephone) {
        if (telephone.length() != 9) {
            System.out.println("Le telephone doit avoir exactement 9 chiffres !");
            return false;
        }
        return true;
    }
    static boolean verifierPrefixe(String telephone) {
        String prefix = telephone.substring(0, 2);

        if (!prefix.equals("77") && !prefix.equals("78") && !prefix.equals("70") && !prefix.equals("76") && !prefix.equals("71")) {

            System.out.println("Le telephone doit commencer par 77, 78, 70, 76 ou 71");
            return false;
        }
        return true;
    }
    static boolean verifierUnicite(String telephone) {
        for (int i = 0; i < nb; i++) {
            if (telephones[i].equals(telephone)) {
                System.out.println("Ce num existe deja dans l'annuaire");
                return false;
            }
        }
        return true;
    }
    static void listerContacts() {
        if (nb == 0) {
            System.out.println("L'annuaire est vide.");
            return;
        }

        System.out.println("\nLISTE DES CONTACTS");
        for (int i = 0; i < nb; i++) {
            afficherContact(i);
        }
    }
    static void afficherContact(int index) {
        System.out.println("Contact " + (index + 1) + ":");
        System.out.println("Nom : " + noms[index]);
        System.out.println("Téléphone : " + telephones[index]);
        System.out.println("Crédit : " + credits[index]);
        System.out.println("Solde : " + soldes[index]);
    }
}