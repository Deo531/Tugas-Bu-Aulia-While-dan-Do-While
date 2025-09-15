
import java.util.Scanner;

public class tebakAngka {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int tebakAngka = 0;
        int angkaBenar = 67;

        System.out.println("===Permainan Tebak Angka===");
        System.out.println("Tebak Angka diantara 0-100: ");
        System.out.println("===========================");
        do { 
            System.out.print("Tebakan Anda: ");
            tebakAngka = input.nextInt();
            
            if (tebakAngka > angkaBenar){
                System.out.println("Tebakan Terlalu Rendah");
                System.out.println("===========================");
            } else if (tebakAngka < angkaBenar){
                System.out.println("Tebakan Terlalu Tinggi");
                System.out.println("===========================");
            } else {
                System.out.println("Selamat Tebakan anda Benar");
                System.out.println("===========================");
            }
        } while (tebakAngka != angkaBenar);
        input.close();
    }
}
