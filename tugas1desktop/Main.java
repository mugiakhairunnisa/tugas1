import java.util.Scanner;
import java.net.IDN;
import java.nio.channels.Pipe.SourceChannel;
import java.text.NumberFormat;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        NumberFormat nf = NumberFormat.getInstance(new Locale("id", "ID"));

        Menu[] daftarMenu = new Menu [8];
        daftarMenu[0] = new Menu ("Ayam Bakar", 30000, "Makanan");
        daftarMenu[1] = new Menu ("Nasi Goreng", 25000, "Makanan");
        daftarMenu[2] = new Menu ("Mie Goreng", 25000, "Makanan");
        daftarMenu[3] = new Menu ("Sate Sapi", 35000, "Makanan");
        daftarMenu[4] = new Menu ("Es Teh", 8000, "Minuman");
        daftarMenu[5] = new Menu ("Jus Jeruk", 10000, "Minuman");
        daftarMenu[6] = new Menu ("Jus Alpukat", 12000, "Minuman");
        daftarMenu[7] = new Menu ("Lemon Tea", 15000, "Minuman");
        
        System.out.println("=== MENU MAKANAN ===");

        System.out.println("1. " + daftarMenu[0].getNama()+ "- Rp." + nf.format (daftarMenu[0].getHarga()));
        System.out.println("2. " + daftarMenu[1].getNama()+ "- Rp." + nf.format (daftarMenu[1].getHarga()));
        System.out.println("3. " + daftarMenu[2].getNama()+ "- Rp." + nf.format (daftarMenu[2].getHarga()));
        System.out.println("4. " + daftarMenu[3].getNama()+ "- Rp." + nf.format (daftarMenu[3].getHarga()));

        System.out.println("=== MENU MINUMAN ===");

        System.out.println("5. " + daftarMenu[4].getNama()+ "- Rp." + nf.format (daftarMenu[4].getHarga()));
        System.out.println("6. " + daftarMenu[5].getNama()+ "- Rp." + nf.format (daftarMenu[5].getHarga()));
        System.out.println("7. " + daftarMenu[6].getNama()+ "- Rp." + nf.format (daftarMenu[6].getHarga()));
        System.out.println("8. " + daftarMenu[7].getNama()+ "- Rp." + nf.format (daftarMenu[7].getHarga()));

        System.out.println("\nMasukan nomor menu dan jumlah (maksimal 4 item). Masukan 0 jika tidak ada menu yang dipilih");

        System.out.println("\nPilih menu nomor 1: ");
        int pilih1 = scanner.nextInt();
        System.out.println("jumlah: ");
        int jumlah1 = scanner.nextInt();

        System.out.println("\nPilih menu nomor 2: ");
        int pilih2 = scanner.nextInt();
        System.out.println("jumlah: ");
        int jumlah2 = scanner.nextInt();

        System.out.println("\nPilih menu nomor 3: ");
        int pilih3 = scanner.nextInt();
        System.out.println("jumlah: ");
        int jumlah3 = scanner.nextInt();

        System.out.println("\nPilih menu nomor 4: ");
        int pilih4 = scanner.nextInt();
        System.out.println("jumlah: ");
        int jumlah4 = scanner.nextInt();

        int subtotal = 0;
        int totalPerItem1 = 0, totalPerItem2 = 0, totalPerItem3 = 0, totalPerItem4 = 0;
        boolean adaMinuman = false;
        int hargaMinumanUntukBogo = 0;
        boolean minumanPertamaDitemukan = false;

        if (pilih1 >= 1 && pilih1 <= 8 && pilih1 > 0) {
            totalPerItem1 = daftarMenu[pilih1 -1].getHarga()*jumlah1;
            subtotal += totalPerItem1;
            if (daftarMenu[pilih1- 1].getKategori().equals("Minuman")&& ! minumanPertamaDitemukan) {
                adaMinuman = true;
                hargaMinumanUntukBogo = daftarMenu[pilih1 - 1].getHarga();
                minumanPertamaDitemukan = true;
            }
        }
        if (pilih2 >= 1 && pilih2 <= 8 && pilih2 > 0) {
            totalPerItem2 = daftarMenu[pilih2 - 1].getHarga()*jumlah2;
            subtotal += totalPerItem2;
            if (daftarMenu[pilih2- 1].getKategori().equals("Minuman")&& ! minumanPertamaDitemukan) {
                adaMinuman = true;
                hargaMinumanUntukBogo = daftarMenu[pilih2 - 1].getHarga();
                minumanPertamaDitemukan = true;
            }
        }
        if (pilih3 >= 1 && pilih3 <= 8 && pilih2 > 0) {
            totalPerItem3 = daftarMenu[pilih3 -1].getHarga()*jumlah3;
            subtotal += totalPerItem3;
            if (daftarMenu[pilih3- 1].getKategori().equals("Minuman")&& ! minumanPertamaDitemukan) {
                adaMinuman = true;
                hargaMinumanUntukBogo = daftarMenu[pilih3 - 1].getHarga();
                minumanPertamaDitemukan = true;
            }
        }
        if (pilih4 >= 1 && pilih4 <= 8 && pilih4 > 0) {
            totalPerItem4 = daftarMenu[pilih4 -1].getHarga()*jumlah4;
            subtotal += totalPerItem2;
            if (daftarMenu[pilih4- 1].getKategori().equals("Minuman")&& ! minumanPertamaDitemukan) {
                adaMinuman = true;
                hargaMinumanUntukBogo = daftarMenu[pilih4 - 1].getHarga();
                minumanPertamaDitemukan = true;
            }
        }
        double diskon = subtotal > 100000 ? subtotal * 0.10 : 0.0;
        double bogoDiskon = (subtotal > 50000 && adaMinuman) ? hargaMinumanUntukBogo : 0.0;
        double subtotalSetelahPromo = subtotal - diskon - bogoDiskon;
        double pajak = subtotalSetelahPromo * 0.10;
        int biayaPelayanan = 20000;
        double totalAkhir = subtotalSetelahPromo + pajak + biayaPelayanan;

        System.out.println("\n=== STRUK PEMBAYARAN ===");

        if (totalPerItem1 > 0)
        System.out.println(daftarMenu[pilih1 - 1].getNama() + "= Rp." + nf.format(totalPerItem1));
        if (totalPerItem2 > 0)
        System.out.println(daftarMenu[pilih2 - 1].getNama() + "= Rp." + nf.format(totalPerItem2));
        if (totalPerItem3 > 0)
        System.out.println(daftarMenu[pilih3 - 1].getNama() + "= Rp." + nf.format(totalPerItem3));
        if (totalPerItem4 > 0)
        System.out.println(daftarMenu[pilih4 - 1].getNama() + "= Rp." + nf.format(totalPerItem4));

        System.out.println("------------------------------------------------------------------------");
        System.out.println("Subtotal Rp " + nf.format(subtotal));
        if (diskon > 0)
        System.out.println("Diskon 10% -Rp. " + nf.format((int)diskon));
        if (bogoDiskon > 0)
        System.out.println("Promo Bogo: -Rp. " + nf.format((int)bogoDiskon));
        System.out.println("Subtotal Setelah Promo: Rp " + nf.format((int)subtotalSetelahPromo));
        System.out.println("Pajak 10%: Rp. " + nf.format((int)pajak));
        System.out.println("Biaya Pelayanan: Rp. " + nf.format((int)biayaPelayanan));
        System.out.println("Total Bayar: Rp. "+ nf.format((int)totalAkhir));

        System.out.println("==== TERIMA KASIH ====");

        scanner.close();;
    }
}
