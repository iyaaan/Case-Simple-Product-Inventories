package ui;

import models.Product;
import models.ProductInventory;

import static ui.MenuHelper.*;

/**
 * ============================================================
 *  AdminMenu — menu untuk mode Admin
 * ============================================================
 */
public class AdminMenu {

    private ProductInventory inventory;

    public AdminMenu(ProductInventory inventory) {
        this.inventory = inventory;
    }

    /** Tampilkan dan jalankan menu admin utama. */
    public void show() {
        while (true) {
            clearScreen();
            header("⚙  MODE ADMIN — TokoKu");
            inventory.displayStats();
            System.out.println();
            System.out.println(BOLD + "  MENU ADMIN:" + RESET);
            System.out.println("  1. Lihat Semua Produk");
            System.out.println("  2. Detail Produk");
            System.out.println("  3. Tambah Stok");
            System.out.println("  4. Jual Produk");
            System.out.println("  5. Beri Diskon");
            System.out.println("  6. Tambah Produk Baru");
            System.out.println("  7. Riwayat Aktivitas");
            System.out.println("  0. Kembali ke Menu Utama");
            divider();

            String choice = readLine("Pilih menu [0-7]: ");

            switch (choice) {
                case "1": menuListProducts();  break;
                case "2": menuDetailProduct(); break;
                case "3": menuAddStock();      break;
                case "4": menuSell();          break;
                case "5": menuDiscount();      break;
                case "6": menuAddProduct();    break;
                case "7": menuViewLog();       break;
                case "0": return;
                default:  error("Pilihan tidak valid.");
            }
        }
    }

    // ── Sub-menus ──────────────────────────────────────────

    private void menuListProducts() {
        clearScreen();
        header("DAFTAR SEMUA PRODUK");
        inventory.displayAllProducts();
        pressEnter();
    }

    private void menuDetailProduct() {
        clearScreen();
        header("DETAIL PRODUK");
        inventory.displayAllProducts();
        String id = readLine("Masukkan ID produk: ").toUpperCase();
        try {
            Product p = inventory.getProduct(id);
            p.displayDetails();
        } catch (Exception e) {
            error(e.getMessage());
        }
        pressEnter();
    }

    private void menuAddStock() {
        clearScreen();
        header("TAMBAH STOK");
        inventory.displayAllProducts();
        String id = readLine("Masukkan ID produk: ").toUpperCase();
        try {
            Product p = inventory.getProduct(id);
            info("Produk: " + p.getName() + " | Stok sekarang: " + p.getStock());
            int qty = readInt("Jumlah stok yang ditambahkan: ");
            String result = inventory.runAction(id, "addStock", qty);
            success(result);
        } catch (Exception e) {
            error(e.getMessage());
        }
        pressEnter();
    }

    private void menuSell() {
        clearScreen();
        header("JUAL PRODUK");
        inventory.displayAllProducts();
        String id = readLine("Masukkan ID produk: ").toUpperCase();
        try {
            Product p = inventory.getProduct(id);
            info("Produk: " + p.getName() + " | Stok: " + p.getStock() + " | Harga: " + Product.formatRp(p.getFinalPrice()));
            int qty = readInt("Jumlah unit yang dijual: ");
            String result = inventory.runAction(id, "sell", qty);
            success(result);
        } catch (Exception e) {
            error(e.getMessage());
        }
        pressEnter();
    }

    private void menuDiscount() {
        clearScreen();
        header("BERI DISKON");
        inventory.displayAllProducts();
        String id = readLine("Masukkan ID produk: ").toUpperCase();
        try {
            Product p = inventory.getProduct(id);
            info("Produk: " + p.getName() + " | Diskon saat ini: " + p.getDiscount() + "%");
            double pct = readDouble("Persentase diskon baru (0-100): ");
            String result = inventory.runAction(id, "discount", pct);
            success(result);
        } catch (Exception e) {
            error(e.getMessage());
        }
        pressEnter();
    }

    private void menuAddProduct() {
        clearScreen();
        header("TAMBAH PRODUK BARU");
        String name     = readLine("Nama produk       : ");
        double price    = readDouble("Harga (Rp)        : ");
        int    stock    = readInt("Stok awal (unit)  : ");
        System.out.println();
        System.out.println("  Kategori tersedia:");
        System.out.println("  1. Pakaian   2. Sepatu   3. Tas");
        System.out.println("  4. Makanan   5. Elektronik   6. Alat Tulis   7. Lainnya");
        String cat = readLine("Kategori          : ");
        // Map angka ke nama kategori
        String[] cats = {"Pakaian","Sepatu","Tas","Makanan","Elektronik","Alat Tulis","Lainnya"};
        String category;
        try {
            int idx = Integer.parseInt(cat) - 1;
            category = (idx >= 0 && idx < cats.length) ? cats[idx] : cat;
        } catch (NumberFormatException e) {
            category = cat.isEmpty() ? "Lainnya" : cat;
        }

        String id = inventory.addProduct(name, price, stock, category);
        success("Produk \"" + name + "\" berhasil ditambahkan dengan ID: " + id);
        pressEnter();
    }

    private void menuViewLog() {
        clearScreen();
        header("RIWAYAT AKTIVITAS");
        inventory.displayLog();
        pressEnter();
    }
}
