public class Es1 {
    public int moltiplica(int a, int b) {
        return a * b;
    }

    public String concatena(String testo, int numero) {
        return testo + numero;

    }
    public String[] inserisciInArray(String[] arrayOriginale, String nuovaStringa) {
        String[] nuovoArray = new String[6];
        nuovoArray[0] = arrayOriginale[0];
        nuovoArray[1] = arrayOriginale[1];
        nuovoArray[2] = nuovaStringa;
        nuovoArray[3] = arrayOriginale[2];
        nuovoArray[4] = arrayOriginale[3];
        nuovoArray[5] = arrayOriginale[4];

        return nuovoArray;
    }
}
