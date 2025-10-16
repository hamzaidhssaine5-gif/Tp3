package ex2;

import java.util.Scanner;

public class Triangle {
    private int hauteur;

    public Triangle(int hauteur) {
        this.hauteur = hauteur;
    }

    public void afficher() {
        for (int i = 1; i <= hauteur; i++) {
            int nbEtoiles = 2 * i - 1;
            for (int j = 0; j < nbEtoiles; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez la hauteur du triangle : ");
        int n = sc.nextInt();

        Triangle triangle = new Triangle(n);
        triangle.afficher();

        sc.close();
    }
}
