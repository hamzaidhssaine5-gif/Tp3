package ex5;

import java.util.Scanner;

public class RotationMatrice {
    private int N;
    private int[][] matrice;

    public RotationMatrice(int N) {
        this.N = N;
        matrice = new int[N][N];
    }

    public void lireMatrice(Scanner sc) {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                matrice[i][j] = sc.nextInt();
            }
        }
    }

    public void afficherMatrice() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(matrice[i][j] + " ");
            }
            System.out.println();
        }
    }

    
    public void rotate90ClockwiseInPlace() {
        
        for (int i = 0; i < N; i++) {
            for (int j = i + 1; j < N; j++) {
                int tmp = matrice[i][j];
                matrice[i][j] = matrice[j][i];
                matrice[j][i] = tmp;
            }
        }
       
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N / 2; j++) {
                int tmp = matrice[i][j];
                matrice[i][j] = matrice[i][N - 1 - j];
                matrice[i][N - 1 - j] = tmp;
            }
        }
    }

   
    public void rotate90CounterClockwiseInPlace() {
      
        for (int i = 0; i < N; i++) {
            for (int j = i + 1; j < N; j++) {
                int tmp = matrice[i][j];
                matrice[i][j] = matrice[j][i];
                matrice[j][i] = tmp;
            }
        }
       
        for (int j = 0; j < N; j++) {
            for (int i = 0; i < N / 2; i++) {
                int tmp = matrice[i][j];
                matrice[i][j] = matrice[N - 1 - i][j];
                matrice[N - 1 - i][j] = tmp;
            }
        }
    }

   
    public void rotate180InPlace() {
        for (int i = 0; i < N / 2; i++) {
            for (int j = 0; j < N; j++) {
                int tmp = matrice[i][j];
                matrice[i][j] = matrice[N - 1 - i][N - 1 - j];
                matrice[N - 1 - i][N - 1 - j] = tmp;
            }
        }
        if (N % 2 == 1) {
            int mid = N / 2;
            for (int j = 0; j < N / 2; j++) {
                int tmp = matrice[mid][j];
                matrice[mid][j] = matrice[mid][N - 1 - j];
                matrice[mid][N - 1 - j] = tmp;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        RotationMatrice rm = new RotationMatrice(N);
        rm.lireMatrice(sc);

        rm.rotate90ClockwiseInPlace();
        rm.afficherMatrice();

        sc.close();
    }
}
