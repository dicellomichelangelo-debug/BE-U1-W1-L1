public class Es3 {
    public static double perimetroRettangolo(double base, double altezza) {
        return 2 * (base + altezza);
    }

    public static int pariDispari(int numero) {
        if (numero % 2 == 0) {
            System.out.println("Il numero è pari");
            return 0;
        } else {
            System.out.println("Il numero è dispari");
            return 1;
        }
    }

    public static double perimetroTriangolo(double a, double b, double c) {
        double p = (a + b + c) / 2.0;
        double area = Math.sqrt(p * (p - a) * (p - b) * (p - c));
        return area;
    }
}
