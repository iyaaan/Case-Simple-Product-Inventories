import models.ProductInventory;
import ui.AdminMenu;
import ui.MenuHelper;
import ui.ShopMenu;

import static ui.MenuHelper.*;

/**
 * ============================================================
 *  TokoKu — Online Shop Product System
 *  Berbasis OOP (Object-Oriented Programming) — Java
 * ============================================================
 *
 *  Cara menjalankan:
 *    1. Compile semua file:
 *       javac -d out -sourcepath src src/Main.java
 *    2. Jalankan:
 *       java -cp out Main
 *
 *    Atau gunakan tombol ▶ Run di VS Code
 *    (butuh extension "Extension Pack for Java")
 * ============================================================
 */
public class Main {

    public static void main(String[] args) {

        // ── Inisialisasi inventaris dengan data awal ───────
        ProductInventory inventory = new ProductInventory();
        inventory.addProduct("Kemeja Linen Putih",    159000, 24, "Pakaian");
        inventory.addProduct("Sepatu Sneakers Putih", 349000,  8, "Sepatu");
        inventory.addProduct("Tas Selempang Kulit",   279000,  5, "Tas");
        inventory.addProduct("Kopi Arabika 250gr",     65000, 42, "Makanan");
        inventory.addProduct("Earphone Wireless",     189000, 17, "Elektronik");
        inventory.addProduct("Notebook Hardcover",     45000,  0, "Alat Tulis");

        // ── Buat menu ──────────────────────────────────────
        AdminMenu adminMenu = new AdminMenu(inventory);
        ShopMenu  shopMenu  = new ShopMenu(inventory);

        // ── Menu utama ─────────────────────────────────────
        while (true) {
            clearScreen();
            printBanner();

            System.out.println(BOLD + "  PILIH MODE:" + RESET);
            System.out.println(CYAN  + "  1. ⚙  Mode Admin   — Kelola stok, harga, diskon" + RESET);
            System.out.println(GREEN + "  2. 🛍  Mode Belanja — Lihat katalog & checkout"   + RESET);
            System.out.println(RED   + "  0. ✗  Keluar"                                     + RESET);
            divider();

            String choice = readLine("Pilih mode [0-2]: ");

            switch (choice) {
                case "1":
                    adminMenu.show();
                    break;
                case "2":
                    shopMenu.show();
                    break;
                case "0":
                    clearScreen();
                    System.out.println();
                    System.out.println(BOLD + GREEN + "  Terima kasih sudah menggunakan TokoKu! 👋" + RESET);
                    System.out.println();
                    return;
                default:
                    error("Pilihan tidak valid. Masukkan 0, 1, atau 2.");
                    MenuHelper.pressEnter();
            }
        }
    }

    // ── Banner ─────────────────────────────────────────────
    private static void printBanner() {
        System.out.println();
        System.out.println(BOLD + BLUE +
                "  ████████╗ ██████╗ ██╗  ██╗ ██████╗ ██╗  ██╗██╗   ██╗" + RESET);
        System.out.println(BOLD + BLUE +
                "     ██╔══╝██╔═══██╗██║ ██╔╝██╔═══██╗██║ ██╔╝██║   ██║" + RESET);
        System.out.println(BOLD + BLUE +
                "     ██║   ██║   ██║█████╔╝ ██║   ██║█████╔╝ ██║   ██║" + RESET);
        System.out.println(BOLD + BLUE +
                "     ██║   ██║   ██║██╔═██╗ ██║   ██║██╔═██╗ ██║   ██║" + RESET);
        System.out.println(BOLD + BLUE +
                "     ██║   ╚██████╔╝██║  ██╗╚██████╔╝██║  ██╗╚██████╔╝" + RESET);
        System.out.println(BOLD + BLUE +
                "     ╚═╝    ╚═════╝ ╚═╝  ╚═╝ ╚═════╝ ╚═╝  ╚═╝ ╚═════╝ " + RESET);
        System.out.println();
        System.out.println(CYAN + "     Online Shop Product System — OOP Java Edition" + RESET);
        System.out.println();
        System.out.println("  " + "═".repeat(55));
        System.out.println();
    }
}
