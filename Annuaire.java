import java.util.Scanner;

public class Annuaire {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String[] noms = new String[5];
        String[] telephones = new String[5];
        int[] credits = new int[5];
        int[] soldes = new int[5];

        int nb = 0; 
        int choix;

        do {
            System.out.println("\n1- Ajouter un contact");
            System.out.println("2- Lister les contacts");
            System.out.println("3- Quitter");

            System.out.print("Choix : ");
            choix = sc.nextInt();
            sc.nextLine(); 

            switch(choix) {

                case 1:
                    if (nb < 5) {

                       

                        

                        boolean valide = true;
                        String nom;
                         do{
                            System.out.print("Nom : ");
                            nom = sc.nextLine();
                         } while (nom.length() == 0);
                         String telephone;
                        do {

                            System.out.print("Telephone : ");
                            telephone = sc.nextLine();
                           if (telephone.length() != 9) {
                            System.out.println("Le telephone doit avoir 9 chiffres !");
                            valide = false;

                            } 

                         String prefix = telephone.substring(0, 2);
                        if (!prefix.equals("77") && prefix.equals("78") && prefix.equals("70") && prefix.equals("71") && prefix.equals("76")){
                            System.out.println("Le telephone doit commencer par 77, 78 , 70, 76 ou 71");
                            valide = false;
                        }

                         for (int i = 0; i < nb; i++) {
                            if (telephones[i].equals(telephone)) {
                                System.out.println("Le telephone deja existant !");
                                valide = false;
                            }
                        }

                        } while (valide == false);

                  
                            noms[nb] = nom;
                            telephones[nb] = telephone;
                            credits[nb] = 0;
                            soldes[nb] = 0;
                            nb++;
                            System.out.println("Contact ajoute");
                        

                    } else {
                        System.out.println("Annuaire plein");
                    }
                    break;

                case 2:
                    for (int i = 0; i < nb; i++) {
                        System.out.println("Le Nom : " + noms[i]);
                        System.out.println("Le Telephone : " + telephones[i]);
                        System.out.println("Le Credit : " + credits[i]);
                        System.out.println("Le Solde : " + soldes[i]);
                    }
                    break;

                case 3:
                    System.out.println("Quitter");
                    break;
            }

    }while (choix != 3);

        sc.close();
    }
}





