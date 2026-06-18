import java.util.Scanner;

public class Etudiant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] noms = new String[100];
        String[] prenoms = new String[100];
        int[] ages = new int[100];
        double[] notes = new double[100];

        int choix;
        int i = 0; 

        do {
            System.out.println("1-Ajouter");
            System.out.println("2-Lister");
            System.out.println("3-Quitter");

            System.out.print("Choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1:
                System.out.println("==========L'ajout des Etudiants==========");
                    System.out.print("Nom: ");
                    noms[i] = sc.nextLine();

                    System.out.print("Prenom: ");
                    prenoms[i] = sc.nextLine();

                    System.out.print("Age: ");
                    ages[i] = sc.nextInt();

                    System.out.print("Note: ");
                    notes[i] = sc.nextDouble();
                    sc.nextLine();

                    i++;

                    System.out.println("Etudaint ajouter avec succe !");
                    break;

                case 2:
                    System.out.println("==========La liste des Etudiants==========");
                    for (int j = 0; j < i; j++) {
                        System.out.println("------------------------");
                        System.out.println("Nom: " + noms[j]);
                        System.out.println("Prenom: " + prenoms[j]);
                        System.out.println("Age: " + ages[j]);
                        System.out.println("Note: " + notes[j]);
                        System.out.println("------------------------");
                    }
                    break;

                case 3:
                    System.out.println("Quitter");
                    break;

                default:
                    System.out.println("Choix invalide");
            }

        } while (choix != 3);

        sc.close();
    }
}