public class Main {
    public static void main(String[] args) {
        System.out.println("Välkommen till " + Parkering.hamtaParkeringshusNamn() + ".");
        Parkering bil = new Bil("ABC123"); // Skapar en bil som refereras via superklassen.
        Parkering motorcykel = new Motorcykel("MCA456"); // Skapar en motorcykel via superklassen.
        Parkering elbil = new Elbil("ELB789"); // Skapar en elbil via superklassen.
        bil.andraParkeradeTimmar(2); // Ställer in bilens giltiga parkeringstid.
        motorcykel.andraParkeradeTimmar(3); // Ställer in motorcykelns giltiga parkeringstid.
        elbil.andraParkeradeTimmar(4); // Ställer in elbilens giltiga parkeringstid.

        Parkering[] fordon = {bil, motorcykel, elbil}; // Samlar fordonen i en lista av superklassen.
        System.out.println("\nParkerade fordon:"); // Skriver en rubrik före fordonslistan.
        for (Parkering parkering : fordon) { // Går igenom varje fordon i listan.
            skrivUtParkering(parkering); // Skriver ut fordonet
        }

        System.out.println("\nTestar ogiltig parkeringstid för bilen (0 timmar):"); // Visar att ett ogiltigt värde ska testas.
        int tidigareTimmar = bil.hamtaParkeradeTimmar(); // Sparar bilens timmar före testet för jämförelse.
        bil.andraParkeradeTimmar(0); // Försöker sätta en otillåten parkeringstid på noll timmar.
        System.out.println("Parkeringstiden var " + tidigareTimmar
                + " timmar och är fortfarande " + bil.hamtaParkeradeTimmar() + " timmar."); // Visar nuvarande värde för att bekräfta att det är oförändrat.
    }

    private static void skrivUtParkering(Parkering parkering) {
        parkering.skrivUtInformation();
    }
}
