import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class tubesAlpro {
    static ArrayList<String> productlist = new ArrayList<>();
    static ArrayList<String> settings = new ArrayList<>(Arrays.asList("Nama toko,", "Alamat Toko", "Terima Kasih"));
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int pil;
        while (true) {
            System.out.println("========= MicroBiz Menu =========");
            System.out.println("1. POS (Transaksi)");
            System.out.println("2. Product List");
            System.out.println("3. Settings");
            System.out.print("Pilih Menu: ");
            pil = sc.nextInt();
            sc.nextLine();

            switch(pil) {
                case 1: posMenu(); break;
                case 2: productList(); break;
                case 3: settings(); break;
                default: System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        }
    }


    // Menu POS
    public static void posMenu() {
        System.out.println("=== POS Menu ===");
        tampilkanprouk();
        System.out.print("Masukkan ID produk: ");
        String id = sc.nextLine();

        int index = cariproduk(id);
        if (index != -1) {
            System.out.print("Masukkan jumlah: ");
            int qty = sc.nextInt();
            int stok = Integer.parseInt(productlist.get(index).get(3));
            sc.nextLine();
            
            if (qty <= stok){
                int harga = Integer.parseInt(productlist.get(index).get(2));
                int total = harga * qty;

                // update stok
                productlist.get(index).set(3, String.valueOf(stok - qty));

                // struk
                System.out.println("==== Struk Pembelian ====");
                System.out.println("        " + printSettings.get(0).toUpperCase());
            }
        } else {
            System.out.println("Produk tidak ditemukan.");
        }
    }

    // Product List

    //Settings

    // method bikin disini semua yaak bray
    static void tampilkanProduk() {
        System.out.println("ID\tNama\tHarga\tStok");
        for (ArrayList<String> row : productList) {
            System.out.println(row.get(0) + "\t" + row.get(1) + "\t" + row.get(2) + "\t" + row.get(3));
        }
    }

    static int cariproduk(String id) {
        for (int i = 0; i < productlist.size(); i++) {
            if (productlist.get(i).get(0).equals(id)) {
                return i;
            }
        }
        return -1;
    }
}
