package models;

/**
 * ============================================================
 *  Class Product — merepresentasikan satu produk di toko
 * ============================================================
 */
public class Product {

    // ── Atribut (private / encapsulation) ─────────────────
    private String  id;
    private String  name;
    private double  price;
    private int     stock;
    private String  category;
    private double  discountPercent; // 0–100

    // ── Constructor ────────────────────────────────────────
    public Product(String id, String name, double price, int stock, String category) {
        this.id              = id;
        this.name            = name;
        this.price           = price;
        this.stock           = stock;
        this.category        = category;
        this.discountPercent = 0;
    }

    // ── Getters ────────────────────────────────────────────
    public String getId()       { return id; }
    public String getName()     { return name; }
    public double getPrice()    { return price; }
    public int    getStock()    { return stock; }
    public String getCategory() { return category; }
    public double getDiscount() { return discountPercent; }

    /** Harga setelah diskon */
    public double getFinalPrice() {
        return price * (1 - discountPercent / 100.0);
    }

    // ── Methods ────────────────────────────────────────────

    /**
     * Tambah stok produk.
     * @param qty jumlah unit yang ditambahkan (harus > 0)
     */
    public String addStock(int qty) {
        if (qty <= 0) throw new IllegalArgumentException("Jumlah harus lebih dari 0.");
        stock += qty;
        return "Stok berhasil ditambah " + qty + " unit. Stok sekarang: " + stock;
    }

    /**
     * Jual produk — mengurangi stok.
     * @param qty jumlah unit yang dijual
     */
    public String sell(int qty) {
        if (qty <= 0) throw new IllegalArgumentException("Jumlah harus lebih dari 0.");
        if (qty > stock) throw new IllegalArgumentException(
            "Stok tidak cukup. Tersisa hanya " + stock + " unit.");
        stock -= qty;
        double total = qty * getFinalPrice();
        return String.format("Terjual %d unit seharga %s. Sisa stok: %d",
                qty, formatRp(total), stock);
    }

    /**
     * Terapkan diskon ke produk.
     * @param pct persentase diskon (0–100)
     */
    public String applyDiscount(double pct) {
        if (pct < 0 || pct > 100)
            throw new IllegalArgumentException("Diskon harus antara 0 dan 100.");
        discountPercent = pct;
        return String.format("Diskon %.0f%% diterapkan. Harga sekarang: %s",
                pct, formatRp(getFinalPrice()));
    }

    /**
     * Beli produk (dari sisi pembeli) — sama seperti sell tapi label berbeda.
     */
    public String buy(int qty) {
        if (qty <= 0) throw new IllegalArgumentException("Jumlah harus lebih dari 0.");
        if (qty > stock) throw new IllegalArgumentException(
            "Stok tidak cukup. Tersisa hanya " + stock + " unit.");
        stock -= qty;
        double total = qty * getFinalPrice();
        return String.format("Pembelian %d unit \"%s\" — Total: %s",
                qty, name, formatRp(total));
    }

    /**
     * Cek apakah produk tersedia sejumlah qty.
     */
    public boolean checkAvailability(int qty) {
        return stock >= qty;
    }

    /**
     * Tampilkan detail produk secara lengkap.
     */
    public void displayDetails() {
        String line = "─".repeat(45);
        System.out.println(line);
        System.out.printf("  ID Produk   : %s%n", id);
        System.out.printf("  Nama        : %s%n", name);
        System.out.printf("  Kategori    : %s%n", category);
        System.out.printf("  Harga Asli  : %s%n", formatRp(price));
        System.out.printf("  Diskon      : %.0f%%%n", discountPercent);
        System.out.printf("  Harga Jual  : %s%n", formatRp(getFinalPrice()));
        System.out.printf("  Stok        : %d unit%n", stock);
        System.out.printf("  Tersedia    : %s%n", stock > 0 ? "Ya" : "Tidak");
        System.out.println(line);
    }

    // ── Helper ─────────────────────────────────────────────
    public static String formatRp(double amount) {
        return String.format("Rp %,.0f", amount);
    }

    @Override
    public String toString() {
        return String.format("%-5s | %-25s | %-12s | %-14s | Diskon: %3.0f%% | Stok: %3d",
                id, name, category, formatRp(getFinalPrice()), discountPercent, stock);
    }
}
