public class Notes {
    public static void main(String[] args) {

        int[] notes = {10, 15, 21, -3, 5, 8, 20, 18, 30, 42, 0};

        int i;

        int nbValides = 0;
        int nbInvalides = 0;
        int nbMoyenne = 0;

        int min = 0;  
        int max = 0;  

        for (i = 0; i < notes.length; i++) {

            System.out.println(notes[i]);

            if (notes[i] >= 0 && notes[i] <= 20) {

                nbValides++;

                if (notes[i] < min) {
                    min = notes[i];
                }

                if (notes[i] > max) {
                    max = notes[i];
                }

                if (notes[i] >= 10) {
                    nbMoyenne++;
                }

            } else {
                nbInvalides++;
            }
        }

        System.out.println("Notes valides : " + nbValides);
        System.out.println("Notes invalides : " + nbInvalides);
        System.out.println("Minimum : " + min);
        System.out.println("Maximum : " + max);
        System.out.println("Etudiants ayant la moyenne : " + nbMoyenne);
    }
}