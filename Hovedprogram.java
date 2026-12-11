import javax.swing.SwingUtilities;

class Hovedprogram {
    public static void main(String[] args) {
        int antRad = 10, antKol = 10;
        if(args.length != 0) {
            antRad = lesPositivtTall(args, 0);
            antKol = lesPositivtTall(args, 1);
        }
        // Swing-komponenter skal opprettes paa event dispatch-traaden (EDT)
        final int rader = antRad, kolonner = antKol;
        SwingUtilities.invokeLater(() -> new ControllerGoL(rader, kolonner));
    }

    private static int lesPositivtTall(String[] args, int indeks) {
        try {
            int tall = Integer.parseInt(args[indeks]);
            if(args.length == 2 && tall > 0) return tall;
        } catch(NumberFormatException | ArrayIndexOutOfBoundsException e) {
            // Faller gjennom til bruksmeldingen under
        }
        System.out.println("Bruk: java Hovedprogram [antRader antKolonner] (positive heltall)");
        System.exit(1);
        return 0;
    }
}
