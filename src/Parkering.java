public abstract class Parkering { // Superklass för alla fordon som parkerar.
    private static final String PARKERINGSHUS_NAMN = "Adams parkeringshus"; // Konstant namn som visas i välkomsttexten.

    private final String registreringsnummer; // Registreringsnumret sätts en gång och ändras aldrig.
    private int parkeradeTimmar = 1; // Minsta tid förparkerin g är en timma.

    public Parkering(String registreringsnummer) { // Tar emot fordonets registreringsnummer.
        this.registreringsnummer = registreringsnummer; // Sparar registreringsnumret i objektet.
    }

    public static String hamtaParkeringshusNamn() { // Gör parkeringshusets namn tillgängligt.
        return PARKERINGSHUS_NAMN; // Returnerar den gemensamma konstanten.
    }

    public String hamtaRegistreringsnummer() { // Ger andra klasser läsåtkomst till registreringsnumret.
        return registreringsnummer; // Returnerar det sparade registreringsnumret.
    }

    public int hamtaParkeradeTimmar() { // Ger andra klasser läsåtkomst till parkeringstiden.
        return parkeradeTimmar; // Returnerar nuvarande antal parkeringstimmar.
    }

    public void andraParkeradeTimmar(int nyaTimmar) { // Ändrar parkeringstiden efter kontroll.
        if (nyaTimmar < 1) { // Stoppar tider som inte uppfyller minimikravet.
            System.out.println("Ändringen stoppades: parkeringstiden måste vara minst 1 timme."); // Förklarar varför värdet inte godkänns.
            return; // Avslutar utan att ändra det sparade värdet.
        }
        parkeradeTimmar = nyaTimmar; // Sparar bara en giltig parkeringstid.
    }

    public abstract void skrivUtInformation(); // Kräver att varje fordonstyp skriver sin egen information.
}
