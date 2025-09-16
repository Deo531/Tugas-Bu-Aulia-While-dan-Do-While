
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
            
            //Tinggi
            if (tebakAngka >= 68 && tebakAngka <= 75){
                System.out.println("Tebakan Mendekati");
                System.out.println("===========================");
            } else if (tebakAngka > angkaBenar){
                System.out.println("Tebakan Terlalu Tinggi");
                System.out.println("===========================");
            }

            //Rendah
            else if (tebakAngka <=66  && tebakAngka >=59){
                System.out.println("Tebakan Mendekati");
                System.out.println("===========================");
            }
            else if (tebakAngka < angkaBenar){
                System.out.println("Tebakan Terlalu Rendah");
                System.out.println("===========================");
            }
            
            //Benar
            else {
                System.out.println("Selamat Tebakan anda Benar");
                System.out.println("===========================");
            }
        } while (tebakAngka != angkaBenar);
        input.close();
    }
}
