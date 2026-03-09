package models;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * ============================================================
 *  Class ProductInventory — mengelola koleksi produk
 * ============================================================
 */
public class ProductInventory {

    // ── Atribut ────────────────────────────────────────────
    private Map<String, Product>  products;
    private List<String>          activityLog;
    private int                   nextId;

    private static final DateTimeFormatter TIME_FMT =
            DateTimeFormatter.ofPattern("HH:mm:ss");

    // ── Constructor ────────────────────────────────────────
    public ProductInventory() {
        this.products    = new LinkedHashMap<>();
        this.activityLog = new ArrayList<>();
        this.nextId      = 1;
    }

    // ── Methods ────────────────────────────────────────────

    /**
     * Tambah produk baru ke inventaris.
     */
    public String addProduct(String name, double price, int stock, String category) {
        String id = String.format("P%03d", nextId++);
        products.put(id, new Product(id, name, price, stock, category));
        String msg = "Produk baru \"" + name + "\" (" + id + ") ditambahkan.";
        pushLog("ADD", msg);
        return id;
    }

    /**
     * Ambil produk berdasarkan ID.
     */
    public Product getProduct(String id) {
        Product p = products.get(id.toUpperCase());
        if (p == null) throw new IllegalArgumentException("Produk " + id + " tidak ditemukan.");
        return p;
    }

    /**
     * Semua produk sebagai List.
     */
    public List<Product> getAllProducts() {
        return new ArrayList<>(products.values());
    }

    /**
     * Jalankan aksi pada produk (addStock / sell / discount / buy).
     */
    public String runAction(String id, String action, double value) {
        Product p = getProduct(id);
        String result;
        switch (action.toLowerCase()) {
            case "addstock":  result = p.addStock((int) value);    break;
            case "sell":      result = p.sell((int) value);        break;
            case "discount":  result = p.applyDiscount(value);     break;
            case "buy":       result = p.buy((int) value);         break;
            default: throw new IllegalArgumentException("Aksi tidak dikenal: " + action);
        }
        pushLog(action.toUpperCase(), result);
        return result;
    }

    /**
     * Tampilkan semua produk dalam bentuk tabel.
     */
    public void displayAllProducts() {
        if (products.isEmpty()) {
            System.out.println("  (Belum ada produk)");
            return;
        }
        System.out.println();
        System.out.println("  " + "═".repeat(95));
        System.out.printf("  %-5s | %-25s | %-12s | %-14s | %-10s | %s%n",
                "ID", "Nama Produk", "Kategori", "Harga Jual", "Diskon", "Stok");
        System.out.println("  " + "─".repeat(95));
        for (Product p : products.values()) {
            System.out.println("  " + p);
        }
        System.out.println("  " + "═".repeat(95));
        System.out.println();
    }

    /**
     * Tampilkan riwayat aktivitas.
     */
    public void displayLog() {
        System.out.println();
        if (activityLog.isEmpty()) {
            System.out.println("  (Belum ada aktivitas)");
            return;
        }
        System.out.println("  " + "═".repeat(70));
        System.out.println("  RIWAYAT AKTIVITAS");
        System.out.println("  " + "─".repeat(70));
        for (String entry : activityLog) {
            System.out.println("  " + entry);
        }
        System.out.println("  " + "═".repeat(70));
        System.out.println();
    }

    /**
     * Statistik ringkas inventaris.
     */
    public void displayStats() {
        long total    = products.size();
        long inStock  = products.values().stream().filter(p -> p.getStock() > 0).count();
        long outStock = products.values().stream().filter(p -> p.getStock() == 0).count();
        long lowStock = products.values().stream()
                .filter(p -> p.getStock() > 0 && p.getStock() <= 5).count();

        System.out.println("  ┌──────────────────────────────┐");
        System.out.printf ("  │  Total Produk   : %-4d       │%n", total);
        System.out.printf ("  │  Tersedia       : %-4d       │%n", inStock);
        System.out.printf ("  │  Stok Menipis   : %-4d       │%n", lowStock);
        System.out.printf ("  │  Stok Habis     : %-4d       │%n", outStock);
        System.out.println("  └──────────────────────────────┘");
    }

    // ── Private helper ─────────────────────────────────────
    private void pushLog(String type, String msg) {
        String time = LocalTime.now().format(TIME_FMT);
        activityLog.add(0, String.format("[%s] %-10s %s", time, type, msg));
        if (activityLog.size() > 50) activityLog.remove(activityLog.size() - 1);
    }
}
