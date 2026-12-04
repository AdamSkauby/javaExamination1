public class Motorcykel extends Parkering {
    private static final double PRIS_PER_TIMME = 7.5;
    private static final String PLATSTYP = "Smal plats";

    public Motorcykel(String registreringsnummer) { // Skapar en motorcykel med dess registreringsnummer.
        super(registreringsnummer); // Skickar registreringsnumret till superklassens konstruktor.
    }

    @Override // Markerar att metoden skriver över superklassens abstrakta metod.
    public void skrivUtInformation() {
        double kostnad = hamtaParkeradeTimmar() * PRIS_PER_TIMME;
        System.out.printf(
                "Motorcykel %s: %s, %d timmar, %.2f kr%n",
                hamtaRegistreringsnummer(), PLATSTYP, hamtaParkeradeTimmar(), kostnad);
    }
}