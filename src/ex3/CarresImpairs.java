package ex3;

import java.util.Scanner;

public class CarresImpairs {
    private int n;
    private int[] valeurs;

    public CarresImpairs(int n) {
        this.n = n;
        this.valeurs = new int[n];
        remplirTableau();
    }

    private void remplirTableau() {
        int nombre = 1;
        for (int i = 0; i < n; i++) {
            valeurs[i] = nombre * nombre;
            nombre += 2;
        }
    }

    public void afficher() {
        System.out.println("Combien de valeurs : " + n);
        int nombre = 1;
        for (int i = 0; i < n; i++) {
            System.out.println(nombre + " a pour carre " + valeurs[i]);
            nombre += 2;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez le nombre de valeurs : ");
        int n = sc.nextInt();

        CarresImpairs tableau = new CarresImpairs(n);
        tableau.afficher();

        sc.close();
    }
}

