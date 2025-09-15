
import java.util.Scanner;

public class PerulanganWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean  kondisi = true;
        int counter = 0;
        String Jawab;

        while (kondisi) {
            System.out.println("Apakah anda ingin keluar program ini? ya/tidak?");
            Jawab = input.next();

            if (Jawab.equalsIgnoreCase("ya")){
                kondisi = false;
            }
            counter++;
        }
        System.out.println("Program Sudah berulang sebantak "+counter+ " kali");   
    }  
}
