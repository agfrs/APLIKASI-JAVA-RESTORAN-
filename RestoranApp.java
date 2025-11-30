import java.util.ArrayList;
import java.util.Scanner;

// Kelas untuk merepresentasikan item menu
class MenuItem {
    private String nama;
    private double harga;
    private String kategori; // "makanan" atau "minuman"
    
    public MenuItem(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }
    
    // Getter methods
    public String getNama() {
        return nama;
    }
    
    public double getHarga() {
        return harga;
    }
    
    public String getKategori() {
        return kategori;
    }
    
    // Setter methods
    public void setNama(String nama) {
        this.nama = nama;
    }
    
    public void setHarga(double harga) {
        this.harga = harga;
    }
    
    public void setKategori(String kategori) {
        this.kategori = kategori;
    }
    
    @Override
    public String toString() {
        return String.format("%s - Rp %.2f (%s)", nama, harga, kategori);
    }
}

// Kelas untuk merepresentasikan item pesanan
class PesananItem {
    private MenuItem menuItem;
    private int jumlah;
    
    public PesananItem(MenuItem menuItem, int jumlah) {
        this.menuItem = menuItem;
        this.jumlah = jumlah;
    }
    
    public MenuItem getMenuItem() {
        return menuItem;
    }
    
    public int getJumlah() {
        return jumlah;
    }
    
    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }
    
    public double getSubtotal() {
        return menuItem.getHarga() * jumlah;
    }
    
    @Override
    public String toString() {
        return String.format("%s x%d - Rp %.2f", menuItem.getNama(), jumlah, getSubtotal());
    }
}

// Kelas utama program restoran
public class RestoranApp {
    private static ArrayList<MenuItem> menuRestoran = new ArrayList<>();
    private static ArrayList<PesananItem> pesanan = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        // Inisialisasi menu default
        inisialisasiMenu();
        
        System.out.println("==========================================");
        System.out.println("      SELAMAT DATANG DI RESTORAN KAMI");
        System.out.println("==========================================");
        
        while (true) {
            tampilkanMenuUtama();
            int pilihan = getIntInput("Pilih menu: ");
            
            switch (pilihan) {
                case 1:
                    menuPemesanan();
                    break;
                case 2:
                    menuPengelolaan();
                    break;
                case 3:
                    System.out.println("\nTerima kasih telah menggunakan aplikasi restoran!");
                    return;
                default:
                    System.out.println("Pilihan tidak valid! Silakan pilih 1-3.");
            }
        }
    }
    
    // Inisialisasi menu default
    private static void inisialisasiMenu() {
        menuRestoran.add(new MenuItem("Nasi Goreng", 25000, "makanan"));
        menuRestoran.add(new MenuItem("Mie Goreng", 20000, "makanan"));
        menuRestoran.add(new MenuItem("Ayam Bakar", 35000, "makanan"));
        menuRestoran.add(new MenuItem("Gado-gado", 18000, "makanan"));
        menuRestoran.add(new MenuItem("Es Teh", 8000, "minuman"));
        menuRestoran.add(new MenuItem("Es Jeruk", 10000, "minuman"));
        menuRestoran.add(new MenuItem("Kopi", 12000, "minuman"));
        menuRestoran.add(new MenuItem("Jus Alpukat", 15000, "minuman"));
    }
    
    // Menu utama
    private static void tampilkanMenuUtama() {
        System.out.println("\n========== MENU UTAMA ==========");
        System.out.println("1. Pemesanan Pelanggan");
        System.out.println("2. Pengelolaan Menu");
        System.out.println("3. Keluar");
        System.out.println("================================");
    }
    
    // Menu pemesanan untuk pelanggan
    private static void menuPemesanan() {
        pesanan.clear(); // Reset pesanan sebelumnya
        
        System.out.println("\n========== PEMESANAN ==========");
        
        while (true) {
            tampilkanDaftarMenu();
            System.out.println("\nKetik 'selesai' untuk menyelesaikan pemesanan");
            String input = getStringInput("Pilih menu (nomor atau nama): ");
            
            if (input.equalsIgnoreCase("selesai")) {
                if (pesanan.isEmpty()) {
                    System.out.println("Pesanan kosong! Silakan pilih menu terlebih dahulu.");
                    continue;
                }
                break;
            }
            
            MenuItem itemTerpilih = cariMenuItem(input);
            if (itemTerpilih == null) {
                System.out.println("Menu tidak ditemukan! Silakan pilih menu yang tersedia.");
                continue;
            }
            
            int jumlah = getIntInput("Jumlah pesanan untuk " + itemTerpilih.getNama() + ": ");
            if (jumlah <= 0) {
                System.out.println("Jumlah harus lebih dari 0!");
                continue;
            }
            
            tambahKePesanan(itemTerpilih, jumlah);
            System.out.println("✅ " + itemTerpilih.getNama() + " x" + jumlah + " ditambahkan ke pesanan");
        }
        
        prosesPembayaran();
    }
    
    // Menu pengelolaan untuk pemilik restoran
    private static void menuPengelolaan() {
        while (true) {
            System.out.println("\n========== PENGELOLAAN MENU ==========");
            System.out.println("1. Tampilkan Daftar Menu");
            System.out.println("2. Tambah Menu Baru");
            System.out.println("3. Ubah Harga Menu");
            System.out.println("4. Hapus Menu");
            System.out.println("5. Kembali ke Menu Utama");
            System.out.println("=====================================");
            
            int pilihan = getIntInput("Pilih opsi: ");
            
            switch (pilihan) {
                case 1:
                    tampilkanDaftarMenu();
                    break;
                case 2:
                    tambahMenuBaru();
                    break;
                case 3:
                    ubahHargaMenu();
                    break;
                case 4:
                    hapusMenu();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Pilihan tidak valid! Silakan pilih 1-5.");
            }
        }
    }
    
    // Menampilkan daftar menu
    private static void tampilkanDaftarMenu() {
        if (menuRestoran.isEmpty()) {
            System.out.println("Menu restoran masih kosong!");
            return;
        }
        
        System.out.println("\n========== DAFTAR MENU ==========");
        System.out.println("No.  Nama Menu\t\tHarga\t\tKategori");
        System.out.println("-----------------------------------------");
        
        for (int i = 0; i < menuRestoran.size(); i++) {
            MenuItem item = menuRestoran.get(i);
            System.out.printf("%-4d %-20s Rp %-10.2f %s%n", 
                (i + 1), item.getNama(), item.getHarga(), item.getKategori());
        }
        System.out.println("=========================================");
    }
    
    // Mencari menu item berdasarkan input (nomor atau nama)
    private static MenuItem cariMenuItem(String input) {
        try {
            int nomor = Integer.parseInt(input);
            if (nomor >= 1 && nomor <= menuRestoran.size()) {
                return menuRestoran.get(nomor - 1);
            }
        } catch (NumberFormatException e) {
            // Jika input bukan angka, cari berdasarkan nama
            for (MenuItem item : menuRestoran) {
                if (item.getNama().equalsIgnoreCase(input)) {
                    return item;
                }
            }
        }
        return null;
    }
    
    // Menambahkan item ke pesanan
    private static void tambahKePesanan(MenuItem item, int jumlah) {
        // Cek apakah item sudah ada di pesanan
        for (PesananItem pesananItem : pesanan) {
            if (pesananItem.getMenuItem().equals(item)) {
                pesananItem.setJumlah(pesananItem.getJumlah() + jumlah);
                return;
            }
        }
        
        // Jika belum ada, tambahkan baru
        pesanan.add(new PesananItem(item, jumlah));
    }
    
    // Proses pembayaran dan cetak struk
    private static void prosesPembayaran() {
        if (pesanan.isEmpty()) {
            System.out.println("Tidak ada pesanan untuk diproses!");
            return;
        }
        
        // Hitung total sebelum diskon
        double subtotal = hitungSubtotal();
        
        // Hitung pajak 10%
        double pajak = subtotal * 0.1;
        
        // Biaya pelayanan
        double biayaPelayanan = 20000;
        
        // Total sebelum diskon
        double totalSebelumDiskon = subtotal + pajak + biayaPelayanan;
        
        // Aplikasikan diskon
        double diskon = 0;
        boolean dapatBonusMinuman = false;
        
        if (subtotal > 100000) {
            diskon = subtotal * 0.1; // Diskon 10%
        } else if (subtotal > 50000) {
            dapatBonusMinuman = true;
        }
        
        // Total akhir
        double totalAkhir = totalSebelumDiskon - diskon;
        
        // Cetak struk
        cetakStruk(subtotal, pajak, biayaPelayanan, diskon, dapatBonusMinuman, totalAkhir);
        
        // Konfirmasi pembayaran
        System.out.println("\nTekan Enter untuk kembali ke menu utama...");
        scanner.nextLine();
    }
    
    // Hitung subtotal pesanan
    private static double hitungSubtotal() {
        double subtotal = 0;
        for (PesananItem item : pesanan) {
            subtotal += item.getSubtotal();
        }
        return subtotal;
    }
    
    // Cetak struk pembayaran
    private static void cetakStruk(double subtotal, double pajak, double biayaPelayanan, 
                                 double diskon, boolean dapatBonusMinuman, double totalAkhir) {
        System.out.println("\n\n==========================================");
        System.out.println("             STRUK PEMBAYARAN");
        System.out.println("==========================================");
        System.out.println("Item yang dipesan:");
        System.out.println("------------------------------------------");
        
        for (PesananItem item : pesanan) {
            System.out.printf("%s x%d\tRp %.2f%n", 
                item.getMenuItem().getNama(), item.getJumlah(), item.getSubtotal());
        }
        
        System.out.println("------------------------------------------");
        System.out.printf("Subtotal:\t\tRp %.2f%n", subtotal);
        System.out.printf("Pajak (10%%):\t\tRp %.2f%n", pajak);
        System.out.printf("Biaya Pelayanan:\tRp %.2f%n", biayaPelayanan);
        
        if (diskon > 0) {
            System.out.printf("Diskon 10%%:\t\t-Rp %.2f%n", diskon);
            System.out.println("🎉 Selamat! Anda mendapatkan diskon 10%");
        }
        
        if (dapatBonusMinuman) {
            System.out.println("🎁 Bonus: Beli 1 Gratis 1 untuk minuman!");
            // Cari minuman pertama dalam pesanan untuk diberikan bonus
            for (PesananItem item : pesanan) {
                if (item.getMenuItem().getKategori().equals("minuman")) {
                    System.out.println("   Gratis 1x " + item.getMenuItem().getNama());
                    break;
                }
            }
        }
        
        System.out.println("------------------------------------------");
        System.out.printf("TOTAL BAYAR:\t\tRp %.2f%n", totalAkhir);
        System.out.println("==========================================");
        System.out.println("Terima kasih atas kunjungan Anda!");
        System.out.println("==========================================\n");
    }
    
    // Tambah menu baru
    private static void tambahMenuBaru() {
        System.out.println("\n--- TAMBAH MENU BARU ---");
        
        String nama = getStringInput("Nama menu: ");
        
        // Cek apakah menu sudah ada
        for (MenuItem item : menuRestoran) {
            if (item.getNama().equalsIgnoreCase(nama)) {
                System.out.println("Menu dengan nama tersebut sudah ada!");
                return;
            }
        }
        
        double harga = getDoubleInput("Harga: ");
        
        String kategori;
        while (true) {
            kategori = getStringInput("Kategori (makanan/minuman): ").toLowerCase();
            if (kategori.equals("makanan") || kategori.equals("minuman")) {
                break;
            }
            System.out.println("Kategori harus 'makanan' atau 'minuman'!");
        }
        
        menuRestoran.add(new MenuItem(nama, harga, kategori));
        System.out.println("✅ Menu berhasil ditambahkan!");
    }
    
    // Ubah harga menu
    private static void ubahHargaMenu() {
        if (menuRestoran.isEmpty()) {
            System.out.println("Menu restoran masih kosong!");
            return;
        }
        
        tampilkanDaftarMenu();
        int nomorMenu = getIntInput("Pilih nomor menu yang akan diubah: ");
        
        if (nomorMenu < 1 || nomorMenu > menuRestoran.size()) {
            System.out.println("Nomor menu tidak valid!");
            return;
        }
        
        MenuItem item = menuRestoran.get(nomorMenu - 1);
        System.out.println("Menu yang dipilih: " + item);
        
        String konfirmasi = getStringInput("Apakah Anda yakin ingin mengubah harga menu ini? (ya/tidak): ");
        if (!konfirmasi.equalsIgnoreCase("ya")) {
            System.out.println("Perubahan dibatalkan.");
            return;
        }
        
        double hargaBaru = getDoubleInput("Masukkan harga baru: ");
        item.setHarga(hargaBaru);
        System.out.println("✅ Harga menu berhasil diubah!");
    }
    
    // Hapus menu
    private static void hapusMenu() {
        if (menuRestoran.isEmpty()) {
            System.out.println("Menu restoran masih kosong!");
            return;
        }
        
        tampilkanDaftarMenu();
        int nomorMenu = getIntInput("Pilih nomor menu yang akan dihapus: ");
        
        if (nomorMenu < 1 || nomorMenu > menuRestoran.size()) {
            System.out.println("Nomor menu tidak valid!");
            return;
        }
        
        MenuItem item = menuRestoran.get(nomorMenu - 1);
        System.out.println("Menu yang akan dihapus: " + item);
        
        String konfirmasi = getStringInput("Apakah Anda yakin ingin menghapus menu ini? (ya/tidak): ");
        if (!konfirmasi.equalsIgnoreCase("ya")) {
            System.out.println("Penghapusan dibatalkan.");
            return;
        }
        
        menuRestoran.remove(nomorMenu - 1);
        System.out.println("✅ Menu berhasil dihapus!");
    }
    
    // Helper methods untuk input
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka! Silakan coba lagi.");
            }
        }
    }
    
    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka! Silakan coba lagi.");
            }
        }
    }
    
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
}