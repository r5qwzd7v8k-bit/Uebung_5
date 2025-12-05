package h2;


import java.util.Arrays;

public class h2_main {

public static void main(String[] args) {

int n = 299; 


int digits = 0;
int[] a = new int[9]; 


int tempN = n;


int arrayIndex = a.length - 1;


do {

int lastDigit = tempN % 10;


a[arrayIndex] = lastDigit;


tempN = tempN / 10;


arrayIndex--;


digits++;

} while (tempN > 0 && arrayIndex >= 0);

System.out.println("Zahl n: " + n);
System.out.println("Anzahl Ziffern (digits): " + digits);
System.out.println("Array a: " + Arrays.toString(a));
}
}