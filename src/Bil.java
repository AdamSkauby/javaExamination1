public class Bil extends Parkering { // Representerar en bil och ärver gemensam parkering från superklassen Parkering.
    private static final double PRIS_PER_TIMME = 15.0; // Anger bilens avgift per timme.
    private static final String PLATSTYP = "Vanlig plats"; // Anger vilken typ av plats bilen använder.

    public Bil(String registreringsnummer) { // Skapar en bil med dess registreringsnummer.
        super(registreringsnummer); // Skickar registreringsnumret till superklassens konstruktor.
    }
    @Override // Markerar att metoden skriver över superklassens abstrakta metod.
    public void skrivUtInformation() { // Skriver ut bilens prakeringsuppgifter.
        double kostnad = hamtaParkeradeTimmar() * PRIS_PER_TIMME; // Räknar ut priset för parkeringstiden.
        System.out.printf( // Skriver ut informationen med formaterade värden.
                "Bil %s: %s, %d timmar, %.2f kr%n", // Bestämmer formatet för bilens utskrift.
                hamtaRegistreringsnummer(), PLATSTYP, hamtaParkeradeTimmar(), kostnad); // Fyller formatet med bilens uppgifter.
    }
}
