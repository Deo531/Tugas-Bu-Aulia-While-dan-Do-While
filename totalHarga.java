
import java.util.Scanner;

public class totalHarga {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int harga;
        int total = 0;

        System.out.println("===Program Hitung Total Harga Buku===");
        System.out.println("Masukkan harga buku satu persatu");
        System.out.println("Ketik 0 jika sudah selesai");
        System.out.println("====================================");

        System.out.print("Masukkan Harga buku : ");
        harga = input.nextInt();

        while (harga != 0) {
            total += harga;
            System.out.print("Masukkan Harga buku berikutnya");
            harga = input.nextInt();
        }
        System.out.println("Total Harga Buku Rp "+total);
        input.close();
    }
}
