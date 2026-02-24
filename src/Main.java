import org.w3c.dom.ls.LSOutput;
import static java.util.function.Predicate.isEqual;

public class Main {

    void main() {

        /*-------direkt vergleich-----*/
        int var1 = 22;
        int var2 = 22;
        //int summe = var1 + var2;
        //System.out.println("summe ist " + summe);

        if (var1 == var2) {
            System.out.println("vergleich ist gleich");
        } else {
            System.out.println("vergleich ist ungleich");
        }

        // alternative schreibweise mit direktm Vergleich
        //System.out.println(var1 == var2 ? "gleich" : "ungleich");

        /*-------vergleiche mit isEqual()-----*/
        int a = 3;
        int b = 2;
        if (isEqual(a, b)) {
            System.out.println("Zahlen sind gleich");
        } else {
            System.out.println("Zahlen sind ungleich");
        }

        /*-------vergleiche mit isEqual()-----*/

        int number = 55;

        // mit IF-bedingung
        /*if (number > 0 && number < 100){
            System.out.println(true);
        } else {
            System.out.println(false);
        }*/
        /*-------mit bool variable-----*/
        boolean ausgabe = (number > 0 && number < 100);
        System.out.println("mit bool variable" + number); // ausgabe: 55

        /*-------direkt in soute-----*/
        System.out.println("direkt in sout: ");
        System.out.println(number > 0 && number < 100); // ausgabe true

        /*-------umgekehrt gedacht-----*/
        boolean ergebnis = !(number <= 0 || number >= 100);
        System.out.println("umgekehrt gedacht " + ergebnis);


/*-------Level 2 – Medium-------*/

        /*----Kombinierte Operation----*/
        int num = 20;
        int div = 5;
        boolean ergebnis2 = (num % div == 0 && num > 0);
        System.out.println("ergebnis2 von Level 2 " + ergebnis2);

        /*----Preisberechnung mit Bedingung----*/
        double preis = 101.09;
        boolean rabatt = true;
        if (rabatt) {
            //preis = preis * 0.9;   // 10 % rabatt
            preis *= 0.9;
        }
        System.out.println("rabatt: " + preis);


        /*----Mehrfachbedingungen----*/
        int geradeNum = 41;
        boolean geradeErgebnis = (geradeNum % 2 == 0 || geradeNum > 50);
        System.out.println(geradeErgebnis);

    }


    boolean isEqual(int x, int y) {
        return x == y;
    }

}




/*
Level 1 – Easy
-Einfache Berechnung:
Erstelle zwei int-Variablen mit beliebigen Werten.
Berechne die Summe und gib sie aus.

-Vergleichsprüfung:
Prüfe, ob zwei Zahlen gleich sind.
Gib "gleich" oder "ungleich" auf der Konsole aus.

-Logische UND-Verknüpfung
Prüfe, ob eine Zahl größer als 0 und kleiner als 100 ist.
Gib das Ergebnis als true oder false aus.
*/

/*
Level 2 – Medium
-Kombinierte Operation
Errechne den Rest (%) einer Division und prüfe, ob das Ergebnis gleich 0 ist.
Nutze &&, um zusätzlich zu prüfen, ob die Ausgangszahl positiv ist.

-Preisberechnung mit Bedingung
Erstelle eine Variable preis und eine boolean-Variable rabatt.
Falls rabatt == true, berechne den neuen Preis mit 10 % Abschlag.
Gib den Endpreis aus.

-Mehrfachbedingungen
Prüfe, ob eine Zahl entweder gerade oder größer als 50 ist.
Nutze dazu ||.

 */