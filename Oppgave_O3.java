import java.util.Scanner;

public class Oppgave_O3 {
    public static void main(String[] args) {
        long f = 1;
        Scanner input = new Scanner(System.in);
        System.out.print("Skriv inn tall: ");
        int n = input.nextInt();

        if(n < 0){
            System.out.print("Fakultetet er ikke gyldig for negative tall.");
        }else {
            for (int a = 1; a <= n; a++) {
                f *= a;
            }
        }
        System.out.println("Fakultet av tallet er: " + f);
    }
}
