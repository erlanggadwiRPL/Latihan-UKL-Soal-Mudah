import java.util.Scanner;
public class LatUKLMudah {
public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double harga;
        double surcharge = 0;
        double biayatmbhan = 0;
        double volume;
        System.out.println("Masukkan jarak: ");
        double jarak = input.nextDouble();
        System.out.println("Masukkan berat: ");
        double berat = input.nextDouble();
        System.out.println("Masukkan lebar: ");
        double lebar = input.nextDouble();
        System.out.println("Masukkan tinggi: ");
        double tinggi = input.nextDouble();
        System.out.println("Masukkan panjang: ");
        double panjang = input.nextDouble();
        volume = panjang * lebar * tinggi;
        if (jarak <= 10) {
            surcharge = 4250;
        } else if (jarak > 10) {
            surcharge = 6000; }
        harga = surcharge * jarak;
        if ( volume > 100 ) {
            biayatmbhan = 50000;
        }
        double hargaakhir = harga + biayatmbhan;

        System.out.println("Jarak tempuh: " + jarak + " km");
        System.out.println("Berat paket: " + berat + " kg");
        System.out.println("Volume : " + volume + ", jumlah yang harus dibayar :" + harga);
        System.out.println("Pajak: " + biayatmbhan);
        System.out.println("Harga setelah pajak: " + hargaakhir);

    }
}