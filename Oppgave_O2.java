import java.util.Scanner;

public class Oppgave_O2 {
    public static void main(String[] args) {
        int a, b;
            b = 10;

        for (a = 0; a < b;) {
         Scanner input = new Scanner(System.in);
         System.out.print("Skriv inn poengsum: ");
         int p = input.nextInt();
            if (p < 0 || p > 100) {
             System.out.println("ugyldig poengsum, skriv på nytt");
            }else if (p <= 39) {
             System.out.println("karakter: F");
             a++;
            } else if (p <= 49) {
             System.out.println("karakter: E");
             a++;
            } else if (p <= 59) {
             System.out.println("karakter: D");
             a++;
            } else if (p <= 79) {
             System.out.println("karakter: C");
             a++;
            } else if (p <= 89) {
             System.out.println("karakter: B");
             a++;
            } else if (p > 90) {
             System.out.println("karakter: A");
             a++;
            }
        }
     }
}
