package h1;


import java.util.Arrays; 

public class h1_main {

public static void main(String[] args) {

int[] myArray = {5, 6, 7, 10};

System.out.println("Originales Array: " + Arrays.toString(myArray));


int start = 0;
int end = myArray.length - 1;


while (start < end) {

int temp = myArray[start];


myArray[start] = myArray[end];

myArray[end] = temp;


start++;
end--;
}

System.out.println("Uhrgedrehtes Array: " + Arrays.toString(myArray));

}
}