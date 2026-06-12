import java.util.Scanner;

public class TableauNotes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("entrer des notes : ");
        int N=sc.nextInt();

        double[] notes = new double[N];
        for (int i = 0; i < N; i++) {
            System.out.println("note " + (i + 1) + " : ");
            notes[i] = sc.nextDouble();
        }

        double somme=0;
        double min=notes [0];
        double max= notes[0];

        for (int i = 0; i < N; i++) {
            somme += notes[i];
            if (notes[i] < min) {
                min = notes[i];
            }
            if (notes[i] > max) {
                max = notes[i];
            }
        }
        double moyenne = somme / N;
        System.out.println("La moyenne est : " + moyenne);
        System.out.println("Le minimum est: " + min);
        System.out.println("Le maximum est : " + max);

        sc.close();
    }
    
}
