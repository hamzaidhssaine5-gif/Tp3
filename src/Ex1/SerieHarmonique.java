package Ex1;
import java.util.Scanner;

public class SerieHarmonique {
    private int n;

    public SerieHarmonique(int n) {
        this.n = n;
    }

    public double calculerSomme() {
        double somme = 0.0;
        for (int i = 1; i <= n; i++) {
            somme += 1.0 / i;
        }
        return somme;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la valeur de n : ");
        int n = sc.nextInt();

        SerieHarmonique serie = new SerieHarmonique(n);
        double somme = serie.calculerSomme();
        System.out.println("La somme des " + n + " premiers termes de la série harmonique est : " + somme);

        sc.close();
    }
}

