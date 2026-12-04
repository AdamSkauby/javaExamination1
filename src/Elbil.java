public class Elbil extends Parkering {
    private static final double PRIS_PER_TIMME = 5.0;
    private static final String PLATSTYP = "Vanlig plats";

    public Elbil(String registreringsnummer) { // Skapar en elbil med dess registreringsnummer.
        super(registreringsnummer); // Skickar registreringsnumret till superklassens konstruktor.
    }
    @Override // Markerar att metoden skriver över superklassens abstrakta metod.
    public void skrivUtInformation() {
        double kostnad = hamtaParkeradeTimmar() * PRIS_PER_TIMME;
        System.out.printf(
                "Elbil %s: %s, %d timmar, %.2f kr%n",
                hamtaRegistreringsnummer(), PLATSTYP, hamtaParkeradeTimmar(), kostnad);
    }
}
