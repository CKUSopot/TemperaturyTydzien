import java.util.Scanner;
/**
 * 1. Wzorując się na przykładzie 1 napisz program TemperaturyTydzień, który poprosi
 * użytkownika o wprowadzenie temperatur z kolejnych 7 dni tygodnia, a następnie
 * wypisze je na ekranie.
 */
public class TemperaturyTydzien {
    public static void main(String[] args) {
        final int iledni = 7;
        float[] temp = new float[iledni];
        Scanner scanner = new Scanner(System.in);
        for (int dni = 0; dni < iledni; dni++) {
            System.out.printf("Podaj temp %d dnia: ", dni + 1);
            temp[dni] = scanner.nextFloat();
        }
        int licznik = 0;
        for(float element: temp){
            licznik++;
            System.out.printf("Temp %d dnia wynosi: %.1f\n", licznik, element);
        }
    }
}