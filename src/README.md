# javaExamination1

## 1. Hur kör man programmet
### Programmet startas genom att köra 'Main.java', och då visas:

Välkommen till Adams parkeringshus.

Parkerade fordon:
Bil ABC123: Vanlig plats, 2 timmar, 30,00 kr
Motorcykel MCA456: Smal plats, 3 timmar, 22,50 kr
Elbil ELB789: Vanlig plats, 4 timmar, 20,00 kr

Testar ogiltig parkeringstid för bilen (0 timmar):
Ändringen stoppades: parkeringstiden måste vara minst 1 timme.
Parkeringstiden var 2 timmar och är fortfarande 2 timmar.

Process finished with exit code 0

## Felsökning

Ett problem som uppstod för mig var att jag först skrev programmet med "feltestet" först (fungerade utmärkt, men såg dumt ut), men när jag sedan skulle flytta det till slutet av programmet så hamnade indenteringen och klammerparenteserna fel, och utskriften blev tokig eftersom den då skrev ut om ett fordon, sedan felet, sedan nästa fordon, sedan felet igen o.s.v. Lösningen var enkel när jag väl hade klurat en stund (att ändra på vart indentering och klammer var till rätt ställe), men det är ju ett rätt typiskt nybörjarfel.

## Hjälpmedel

Mitt huvudsakliga hjälpmedel har varit kursmaterialet, men jag använde även boken "Java 25 The Complete Guide" av S R Suraj för saker jag inte hittade i kursmaterialet. Slutligen så använde jag mig av GitHub Copilot för att få bra förklarande kommentarer eftersom jag själv inte är så bra på sådana, tog dock bort eller skrev om många av dessa kommentarer, då de blev lite för utförliga.

## Ny sort

De rader jag lade till i Main var:
```java
Parkering elbil = new Elbil("ELB789"); // Skapar en elbil via superklassen. 
```
och
```java
elbil.andraParkeradeTimmar(4); // Ställer in elbilens giltiga parkeringstid.
```
Vilket var det enda som behövdes för att lägga till en ny sort fordon, eftersom jag redan hade gjort det mesta i superklassen och de andra subklasserna. Jag behövde även lägga till en ny subklass "Elbil" som ärver från superklassen "Parkering", men det var inte så mycket kod som behövdes där heller.

