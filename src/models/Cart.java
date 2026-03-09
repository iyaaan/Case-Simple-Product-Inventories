package models;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * ============================================================
 *  Class Cart — keranjang belanja pembeli
 * ============================================================
 */
public class Cart {

    // ── Atribut ────────────────────────────────────────────
    private Map<String, Integer> items;   // productId -> qty

    // ── Constructor ────────────────────────────────────────
    public Cart() {
        this.items = new LinkedHashMap<>();
    }

    // ── Methods ────────────────────────────────────────────

    /** Tambah 1 unit produk ke keranjang. */
    public void addItem(String productId) {
        items.merge(productId, 1, Integer::sum);
    }

    /** Tambah sejumlah qty produk ke keranjang. */
    public void addItem(String productId, int qty) {
        if (qty <= 0) throw new IllegalArgumentException("Qty harus > 0.");
        items.merge(productId, qty, Integer::sum);
    }

    /** Kurangi 1 unit. Jika qty jadi 0, item dihapus. */
    public void removeItem(String productId) {
        if (!items.containsKey(productId)) return;
        int current = items.get(productId);
        if (current <= 1) items.remove(productId);
        else items.put(productId, current - 1);
    }

    /** Hapus semua item dari keranjang. */
    public void clear() {
        items.clear();
    }

    /** Jumlah total unit di keranjang. */
    public int getTotalCount() {
        return items.values().stream().mapToInt(Integer::intValue).sum();
    }

    /** Cek apakah keranjang kosong. */
    public boolean isEmpty() {
        return items.isEmpty();
    }

    /** Ambil semua item (map productId -> qty). */
    public Map<String, Integer> getItems() {
        return new LinkedHashMap<>(items);
    }

    /** Qty item tertentu di keranjang (0 kalau tidak ada). */
    public int getQty(String productId) {
        return items.getOrDefault(productId, 0);
    }

    /**
     * Hitung total harga seluruh keranjang.
     * @param inventory sumber data harga produk
     */
    public double getTotal(ProductInventory inventory) {
        double total = 0;
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            try {
                Product p = inventory.getProduct(entry.getKey());
                total += p.getFinalPrice() * entry.getValue();
            } catch (Exception ignored) {}
        }
        return total;
    }

    /**
     * Tampilkan isi keranjang.
     */
    public void display(ProductInventory inventory) {
        if (isEmpty()) {
            System.out.println("  Keranjang masih kosong.");
            return;
        }
        System.out.println();
        System.out.println("  " + "═".repeat(70));
        System.out.println("  KERANJANG BELANJA");
        System.out.println("  " + "─".repeat(70));
        System.out.printf("  %-5s | %-25s | %5s | %14s | %14s%n",
                "ID", "Nama", "Qty", "Harga Satuan", "Subtotal");
        System.out.println("  " + "─".repeat(70));
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            try {
                Product p   = inventory.getProduct(entry.getKey());
                int     qty = entry.getValue();
                System.out.printf("  %-5s | %-25s | %5d | %14s | %14s%n",
                        p.getId(), p.getName(), qty,
                        Product.formatRp(p.getFinalPrice()),
                        Product.formatRp(p.getFinalPrice() * qty));
            } catch (Exception ignored) {}
        }
        System.out.println("  " + "─".repeat(70));
        System.out.printf("  %-41s %5s   %14s%n",
                "", "TOTAL", Product.formatRp(getTotal(inventory)));
        System.out.println("  " + "═".repeat(70));
        System.out.println();
    }
}
