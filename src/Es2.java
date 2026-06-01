import java.util.Scanner;

public class Es2 {
    public static void eseguiEsercizio() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Inserisci la prima stringa: ");
        String s1 = scanner.nextLine();
        System.out.print("Inserisci la seconda stringa: ");
        String s2 = scanner.nextLine();
        System.out.print("Inserisci la terza stringa: ");
        String s3 = scanner.nextLine();

        String ordineSemplice = s1 + s2 + s3;
        String ordineInverso = s3 + s2 + s1;
        System.out.println("Ordine di inserimento: " + ordineSemplice);
        System.out.println("Ordine inverso: " + ordineInverso);

    }
}
