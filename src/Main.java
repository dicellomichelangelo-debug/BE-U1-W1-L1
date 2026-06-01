import java.util.Arrays;
import java.util.Scanner;

public class Main {
    static void main() {
        Es1 calco = new Es1();
        System.out.println("--- moltiplica ---");
        int prodotto = calco.moltiplica(5, 4);
        System.out.println("Risultato moltiplicazione: " + prodotto);

        System.out.println("---concatena---");
        String concatenazione = calco.concatena("Voto: ", 30);
        System.out.println("Risultato concatenazione: " + concatenazione);

        System.out.println("--- inserisciInArray ---");
        String[] elementiPartenza = {"Uno", "Due", "Quattro", "Cinque", "Sei"};
        System.out.println("Array originale: " + Arrays.toString(elementiPartenza));

        String[] risultatoArray = calco.inserisciInArray(elementiPartenza, "Tre");

        System.out.println("Nuovo array ordinato: " + Arrays.toString(risultatoArray));

        System.out.println("---Es2---");
        Es2.eseguiEsercizio();

        System.out.println("---Es3---");
        Scanner scanner = new Scanner(System.in);
        System.out.println("--Perimetro rettangolo--");

        System.out.println("Inserisci la base: ");
        double base = scanner.nextDouble();
        System.out.println("Inserisci l'altezza: ");
        double altezza = scanner.nextDouble();
        double perimetroRet = Es3.perimetroRettangolo(base, altezza);
        System.out.println("Il perimetro del rettangolo è: " + perimetroRet);

        System.out.println("--Pari o dispari--");
        System.out.println("Inserisci un numero intero: ");
        int numero = scanner.nextInt();
        int risultatoPariDispari = Es3.pariDispari(numero);
        System.out.println("Risultato (0=pari, 1=dispari): " + risultatoPariDispari);

        System.out.println("--Calcolo area triangolo (Erone)--");
        System.out.println("Inserisci il lato A: ");
        double latoA = scanner.nextDouble();
        System.out.println("Inserisci il lato B: ");
        double latoB = scanner.nextDouble();
        System.out.println("Inserisci il lato C: ");
        double latoC = scanner.nextDouble();
        double areaTriangolo = Es3.perimetroTriangolo(latoA, latoB, latoC);
        System.out.println("L'area del triangolo è: " + areaTriangolo);
        scanner.close();
    }
}
