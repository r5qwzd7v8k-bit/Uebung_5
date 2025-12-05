package h3;


import java.util.Arrays;

public class h3_main {

public static void main(String[] args) {

int[][] einheiten = new int[2][15];


einheiten[0] = new int[]{50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1};


int input = 6279; 

System.out.println("Zu zerlegender Betrag (in Cent): " + input);


int restBetrag = input;


for (int i = 0; i < einheiten[0].length; i++) {
int wert = einheiten[0][i];



int anzahlStuecke = restBetrag / wert;


einheiten[1][i] = anzahlStuecke;


restBetrag = restBetrag % wert;
}


System.out.println("Geldwerte (Zeile 0): " + Arrays.toString(einheiten[0]));


System.out.println("Stückzahlen (Zeile 1): " + Arrays.toString(einheiten[1]));

int gesamtMuenzen = 0;
for (int anzahl : einheiten[1]) {
gesamtMuenzen += anzahl;
}
System.out.println("Gesamtzahl der Münzen/Scheine: " + gesamtMuenzen);

}
}