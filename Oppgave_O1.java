import java.util.Scanner;

import static java.lang.Integer.parseInt;
import static javax.swing.JOptionPane.showInputDialog;

public class Oppgave_O1 {
    public static void main(String[] args) {
        int n;

        String brtInn = showInputDialog("Skriv inn bruttoinntekt: ");
        int bi = parseInt(brtInn);

        if (bi <= 217400) {
            System.out.println("Du har ingen trinnskatt");
        } else if (217401 < bi && bi < 306050) {
            double v = bi * 0.017;
            System.out.println("Du har trinnskatt på 1,7%, som blir : " + v + "kr");
        } else if (306051 < bi && bi < 697150) {
            double v = bi * 0.04;
            System.out.println("Du har en trinnskatt på 4%, som blir : " + v + "kr");
        } else if (697151 < bi && bi < 942400) {
            double v = bi * 0.137;
            System.out.println("Du har en trinnskatt på 13.7%, som blir : " + v + "kr");
        } else if (942401 < bi && bi < 1410740) {
            double v = bi * 0.167;
            System.out.println("Du har en trinnskatt på 16.7%, som blir : " + v + "kr");
        } else if (1410741 < bi) {
            double v = bi * 0.177;
            System.out.println("Du har en trinnskatt på 17.7%, som blir : " + v + "kr");
        }
    }
}
