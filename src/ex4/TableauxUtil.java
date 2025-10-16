package ex4;

public class TableauxUtil {
    
    public static void affiche(double t[][]) {
        for (int i = 0; i < t.length; i++) {
            for (int j = 0; j < t[i].length; j++) {
                System.out.print(t[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static boolean regulier(double t[][]) {
        if (t.length == 0) return true;
        int taille = t[0].length;
        for (int i = 1; i < t.length; i++) {
            if (t[i].length != taille) return false;
        }
        return true;
    }

    public static double[] sommeLignes(double t[][]) {
        double[] somme = new double[t.length];
        for (int i = 0; i < t.length; i++) {
            double s = 0;
            for (int j = 0; j < t[i].length; j++) {
                s += t[i][j];
            }
            somme[i] = s;
        }
        return somme;
    }

    public static double[][] somme(double[][] t1, double[][] t2) {
        if (!regulier(t1) || !regulier(t2)) return null;
        if (t1.length != t2.length || t1[0].length != t2[0].length) return null;

        double[][] resultat = new double[t1.length][t1[0].length];
        for (int i = 0; i < t1.length; i++) {
            for (int j = 0; j < t1[i].length; j++) {
                resultat[i][j] = t1[i][j] + t2[i][j];
            }
        }
        return resultat;
    }

    public static void main(String[] args) {
        double[][] t1 = {{1,2,3}, {4,5,6}, {7,8,9}};
        double[][] t2 = {{9,8,7}, {6,5,4}, {3,2,1}};

        System.out.println("Tableau t1 :");
        affiche(t1);

        System.out.println("\nTableau t2 :");
        affiche(t2);

        System.out.println("\nEst-ce que t1 est régulier ? " + regulier(t1));
        System.out.println("Est-ce que t2 est régulier ? " + regulier(t2));

        System.out.println("\nSomme des lignes de t1 :");
        double[] sommeLignesT1 = sommeLignes(t1);
        for (double s : sommeLignesT1) {
            System.out.println(s);
        }

        System.out.println("\nSomme de t1 et t2 :");
        double[][] sommeT1T2 = somme(t1, t2);
        if (sommeT1T2 != null) {
            affiche(sommeT1T2);
        } else {
            System.out.println("Impossible de sommer les tableaux.");
        }
    }
}
