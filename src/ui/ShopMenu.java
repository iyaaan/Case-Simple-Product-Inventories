package ui;

import models.Cart;
import models.Product;
import models.ProductInventory;

import java.util.List;
import java.util.Map;

import static ui.MenuHelper.*;

/**
 * ============================================================
 *  ShopMenu — menu untuk mode Belanja (Pembeli)
 * ============================================================
 */
public class ShopMenu {

    private ProductInventory inventory;
    private Cart             cart;

    public ShopMenu(ProductInventory inventory) {
        this.inventory = inventory;
        this.cart      = new Cart();
    }

    /** Tampilkan dan jalankan menu toko. */
    public void show() {
        while (true) {
            clearScreen();
            header("🛍️  MODE BELANJA — TokoKu");

            if (!cart.isEmpty()) {
                System.out.println(YELLOW + "  🛒 Keranjang: " + cart.getTotalCount()
                        + " item  |  Total: " + Product.formatRp(cart.getTotal(inventory)) + RESET);
                System.out.println();
            }

            System.out.println(BOLD + "  MENU BELANJA:" + RESET);
            System.out.println("  1. Lihat Katalog Produk");
            System.out.println("  2. Tambah ke Keranjang");
            System.out.println("  3. Lihat Keranjang");
            System.out.println("  4. Hapus Item dari Keranjang");
            System.out.println("  5. Kosongkan Keranjang");
            System.out.println("  6. Checkout / Bayar");
            System.out.println("  0. Kembali ke Menu Utama");
            divider();

            String choice = readLine("Pilih menu [0-6]: ");

            switch (choice) {
                case "1": menuCatalog();     break;
                case "2": menuAddToCart();   break;
                case "3": menuViewCart();    break;
                case "4": menuRemoveItem();  break;
                case "5": menuClearCart();   break;
                case "6": menuCheckout();    break;
                case "0": return;
                default:  error("Pilihan tidak valid.");
            }
        }
    }

    // ── Sub-menus ──────────────────────────────────────────

    private void menuCatalog() {
        clearScreen();
        header("KATALOG PRODUK");
        List<Product> all = inventory.getAllProducts();
        boolean hasAvailable = false;

        System.out.println("  " + "═".repeat(95));
        System.out.printf("  %-5s | %-25s | %-12s | %-14s | %-10s | %s%n",
                "ID", "Nama Produk", "Kategori", "Harga Jual", "Diskon", "Stok");
        System.out.println("  " + "─".repeat(95));

        for (Product p : all) {
            if (p.getStock() > 0) {
                String stockLabel = p.getStock() <= 5
                        ? YELLOW + p.getStock() + " (menipis)" + RESET
                        : GREEN  + p.getStock() + " unit" + RESET;
                System.out.printf("  %-5s | %-25s | %-12s | %-14s | %5.0f%%     | %s%n",
                        p.getId(), p.getName(), p.getCategory(),
                        Product.formatRp(p.getFinalPrice()),
                        p.getDiscount(), stockLabel);
                hasAvailable = true;
            }
        }

        if (!hasAvailable) {
            System.out.println("  (Semua produk sedang kosong)");
        }
        System.out.println("  " + "═".repeat(95));
        pressEnter();
    }

    private void menuAddToCart() {
        clearScreen();
        header("TAMBAH KE KERANJANG");
        menuCatalogSimple();

        String id = readLine("Masukkan ID produk: ").toUpperCase();
        try {
            Product p = inventory.getProduct(id);
            if (p.getStock() == 0) {
                error("Produk ini sedang habis.");
                pressEnter();
                return;
            }
            info("Produk   : " + p.getName());
            info("Harga    : " + Product.formatRp(p.getFinalPrice()));
            info("Stok     : " + p.getStock() + " unit");
            info("Di keranjang: " + cart.getQty(id) + " unit");

            int max = p.getStock() - cart.getQty(id);
            if (max <= 0) {
                error("Stok habis untuk produk ini.");
                pressEnter();
                return;
            }
            int qty = readInt("Jumlah yang ingin dibeli (maks " + max + "): ");
            if (qty > max) {
                error("Jumlah melebihi stok tersedia.");
                pressEnter();
                return;
            }
            cart.addItem(id, qty);
            success(qty + "x \"" + p.getName() + "\" ditambahkan ke keranjang!");
        } catch (Exception e) {
            error(e.getMessage());
        }
        pressEnter();
    }

    private void menuViewCart() {
        clearScreen();
        header("KERANJANG BELANJA");
        cart.display(inventory);
        pressEnter();
    }

    private void menuRemoveItem() {
        clearScreen();
        header("HAPUS ITEM DARI KERANJANG");
        cart.display(inventory);
        if (cart.isEmpty()) { pressEnter(); return; }

        String id = readLine("Masukkan ID produk yang dihapus: ").toUpperCase();
        int before = cart.getQty(id);
        if (before == 0) {
            error("Produk " + id + " tidak ada di keranjang.");
        } else {
            cart.removeItem(id);
            success("1 unit produk " + id + " dihapus dari keranjang.");
        }
        pressEnter();
    }

    private void menuClearCart() {
        if (cart.isEmpty()) {
            error("Keranjang sudah kosong.");
            pressEnter();
            return;
        }
        String confirm = readLine("Kosongkan semua isi keranjang? (y/n): ");
        if (confirm.equalsIgnoreCase("y")) {
            cart.clear();
            success("Keranjang berhasil dikosongkan.");
        } else {
            info("Dibatalkan.");
        }
        pressEnter();
    }

    private void menuCheckout() {
        clearScreen();
        header("CHECKOUT / PEMBAYARAN");
        cart.display(inventory);

        if (cart.isEmpty()) {
            error("Keranjang masih kosong! Tambahkan produk terlebih dahulu.");
            pressEnter();
            return;
        }

        double total = cart.getTotal(inventory);
        System.out.println(BOLD + GREEN + "  Total yang harus dibayar: " + Product.formatRp(total) + RESET);
        System.out.println();
        String confirm = readLine("Konfirmasi pembayaran? (y/n): ");

        if (!confirm.equalsIgnoreCase("y")) {
            info("Checkout dibatalkan.");
            pressEnter();
            return;
        }

        // Proses pembelian — gunakan method buy() dari Product
        System.out.println();
        System.out.println(BOLD + "  🎉 STRUK BELANJA" + RESET);
        System.out.println("  " + "═".repeat(60));
        System.out.println("  TokoKu — Terima kasih sudah berbelanja!");
        System.out.println("  " + "─".repeat(60));

        boolean allOk = true;
        double grandTotal = 0;

        for (Map.Entry<String, Integer> entry : cart.getItems().entrySet()) {
            try {
                String result = inventory.runAction(entry.getKey(), "buy", entry.getValue());
                Product p = inventory.getProduct(entry.getKey());
                double subtotal = (p.getFinalPrice() + (p.getDiscount() > 0 ? 0 : 0))
                        * entry.getValue();
                // Hitung ulang subtotal dari harga final
                subtotal = inventory.getProduct(entry.getKey()).getFinalPrice() * entry.getValue();
                grandTotal += subtotal;
                System.out.printf("  %-30s x%d  %s%n",
                        inventory.getProduct(entry.getKey()).getName(),
                        entry.getValue(),
                        Product.formatRp(subtotal));
            } catch (Exception e) {
                error("Gagal memproses: " + e.getMessage());
                allOk = false;
            }
        }

        System.out.println("  " + "─".repeat(60));
        System.out.printf("  %-33s %s%n", "TOTAL PEMBAYARAN:", Product.formatRp(total));
        System.out.println("  " + "═".repeat(60));
        System.out.println();

        if (allOk) {
            cart.clear();
            success("Pembayaran berhasil! Terima kasih. 🎉");
        }
        pressEnter();
    }

    // ── Helper ─────────────────────────────────────────────
    private void menuCatalogSimple() {
        System.out.printf("  %-5s | %-25s | %-14s | %s%n", "ID", "Nama", "Harga", "Stok");
        System.out.println("  " + "─".repeat(60));
        for (Product p : inventory.getAllProducts()) {
            if (p.getStock() > 0) {
                System.out.printf("  %-5s | %-25s | %-14s | %d unit%n",
                        p.getId(), p.getName(),
                        Product.formatRp(p.getFinalPrice()), p.getStock());
            }
        }
        System.out.println("  " + "─".repeat(60));
        System.out.println();
    }
}
