import java.util.Scanner;

public class tubesAlpro {
    // Kapasitas 100 produk, 4 kolom: [0]Nama, [1]SKU, [2]Stok, [3]Harga
    static String[][] products = new String[100][4];
    static int count = 0; 
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int pilihan;
        do {
            System.out.println("\n=== SISTEM MANAJEMEN PRODUK (Tubes Alpro) ===");
            System.out.println("1. Tampilkan Semua Produk (Read)");
            System.out.println("2. Tambah Produk Baru (Create)");
            System.out.println("3. Update Data Produk (Update)");
            System.out.println("4. Hapus Produk (Delete)");
            System.out.println("5. Cari Produk (Search)");
            System.out.println("6. Urutkan Produk Berdasarkan Harga (Sort)");
            System.out.println("7. Keluar");
            System.out.print("Pilih menu: ");
            
            while (!input.hasNextInt()) { // Validasi input angka
                System.out.println("Masukkan angka yang valid!");
                input.next();
            }
            pilihan = input.nextInt();
            input.nextLine(); 

            switch (pilihan) {
                case 1: showProducts(); break;
                case 2: addProduct(); break;
                case 3: updateProduct(); break;
                case 4: deleteProduct(); break;
                case 5: searchProduct(); break;
                case 6: sortProducts(); break;
                case 7: System.out.println("Terima kasih!"); break;
                default: System.out.println("Pilihan tidak tersedia.");
            }
        } while (pilihan != 7);
    }

    // --- 1. READ (Tampilkan Data) ---
    static void showProducts() {
        if (count == 0) {
            System.out.println("Daftar produk kosong.");
            return;
        }
        printHeader();
        for (int i = 0; i < count; i++) {
            System.out.printf("%-3d | %-20s | %-10s | %-5s | %-10s\n", 
                i, products[i][0], products[i][1], products[i][2], products[i][3]);
        }
    }

    // --- 2. CREATE (Tambah Data) ---
    static void addProduct() {
        if (count >= products.length) {
            System.out.println("Kapasitas penuh!");
            return;
        }
        System.out.print("Nama Produk : ");
        products[count][0] = input.nextLine();
        System.out.print("SKU         : ");
        products[count][1] = input.nextLine();
        System.out.print("Stok        : ");
        products[count][2] = input.nextLine();
        System.out.print("Harga       : ");
        products[count][3] = input.nextLine();
        
        count++;
        System.out.println("Produk berhasil ditambahkan!");
    }

    // --- 3. UPDATE (Ubah Data) ---
    static void updateProduct() {
        showProducts();
        if (count == 0) return;
        
        System.out.print("Masukkan ID produk yang ingin diubah: ");
        int id = input.nextInt();
        input.nextLine();

        if (id >= 0 && id < count) {
            System.out.print("Nama Baru  : ");
            products[id][0] = input.nextLine();
            System.out.print("SKU Baru   : ");
            products[id][1] = input.nextLine();
            System.out.print("Stok Baru  : ");
            products[id][2] = input.nextLine();
            System.out.print("Harga Baru : ");
            products[id][3] = input.nextLine();
            System.out.println("Update berhasil!");
        } else {
            System.out.println("ID tidak ditemukan!");
        }
    }

    // --- 4. DELETE (Hapus Data) ---
    static void deleteProduct() {
        showProducts();
        if (count == 0) return;

        System.out.print("Masukkan ID produk yang ingin dihapus: ");
        int id = input.nextInt();

        if (id >= 0 && id < count) {
            for (int i = id; i < count - 1; i++) {
                products[i] = products[i + 1];
            }
            count--;
            System.out.println("Produk berhasil dihapus!");
        } else {
            System.out.println("ID tidak ditemukan!");
        }
    }

    // --- 5. SEARCH (Cari Berdasarkan Nama) ---
    static void searchProduct() {
        System.out.print("Masukkan kata kunci nama produk: ");
        String key = input.nextLine().toLowerCase();
        boolean found = false;

        printHeader();
        for (int i = 0; i < count; i++) {
            if (products[i][0].toLowerCase().contains(key)) {
                System.out.printf("%-3d | %-20s | %-10s | %-5s | %-10s\n", 
                    i, products[i][0], products[i][1], products[i][2], products[i][3]);
                found = true;
            }
        }
        if (!found) System.out.println("Produk tidak ditemukan.");
    }

    // --- 6. SORT (Urutkan Berdasarkan Harga - Bubble Sort) ---
    static void sortProducts() {
        if (count < 2) {
            System.out.println("Produk kurang dari 2, tidak perlu diurutkan.");
            return;
        }

        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                // Konversi string harga ke integer untuk dibandingkan
                int harga1 = Integer.parseInt(products[j][3]);
                int harga2 = Integer.parseInt(products[j+1][3]);

                if (harga1 > harga2) {
                    // Tukar posisi array
                    String[] temp = products[j];
                    products[j] = products[j + 1];
                    products[j + 1] = temp;
                }
            }
        }
        System.out.println("Produk berhasil diurutkan berdasarkan harga terendah!");
        showProducts();
    }

    // Helper untuk header tabel
    static void printHeader() {
        System.out.println("---------------------------------------------------------");
        System.out.printf("%-3s | %-20s | %-10s | %-5s | %-10s\n", "ID", "Nama", "SKU", "Stok", "Harga");
        System.out.println("---------------------------------------------------------");
    }
}