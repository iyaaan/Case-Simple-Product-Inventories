package ui;

import java.util.Scanner;

/**
 * Helper untuk input/output konsol.
 */
public class MenuHelper {

    private static final Scanner sc = new Scanner(System.in);

    // ── Warna ANSI ─────────────────────────────────────────
    public static final String RESET  = "\u001B[0m";
    public static final String BOLD   = "\u001B[1m";
    public static final String BLUE   = "\u001B[34m";
    public static final String CYAN   = "\u001B[36m";
    public static final String GREEN  = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String RED    = "\u001B[31m";
    public static final String WHITE  = "\u001B[37m";
    public static final String BG_BLUE= "\u001B[44m";

    // ── Input helpers ──────────────────────────────────────

    public static String readLine(String prompt) {
        System.out.print("  " + prompt);
        return sc.nextLine().trim();
    }

    public static int readInt(String prompt) {
        while (true) {
            System.out.print("  " + prompt);
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(RED + "  ✗ Masukkan angka bulat yang valid." + RESET);
            }
        }
    }

    public static double readDouble(String prompt) {
        while (true) {
            System.out.print("  " + prompt);
            String input = sc.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println(RED + "  ✗ Masukkan angka yang valid." + RESET);
            }
        }
    }

    // ── Print helpers ──────────────────────────────────────

    public static void success(String msg) {
        System.out.println("\n" + GREEN + "  ✓ " + msg + RESET + "\n");
    }

    public static void error(String msg) {
        System.out.println("\n" + RED + "  ✗ " + msg + RESET + "\n");
    }

    public static void info(String msg) {
        System.out.println(CYAN + "  ℹ " + msg + RESET);
    }

    public static void header(String title) {
        System.out.println();
        System.out.println(BOLD + BLUE + "  ╔══════════════════════════════════════════════╗" + RESET);
        System.out.printf (BOLD + BLUE + "  ║  %-44s║%n" + RESET, title);
        System.out.println(BOLD + BLUE + "  ╚══════════════════════════════════════════════╝" + RESET);
        System.out.println();
    }

    public static void sectionTitle(String title) {
        System.out.println();
        System.out.println(BOLD + CYAN + "  ┌─ " + title + " " + "─".repeat(Math.max(0, 42 - title.length())) + "┐" + RESET);
        System.out.println();
    }

    public static void pressEnter() {
        System.out.print(YELLOW + "\n  Tekan Enter untuk melanjutkan..." + RESET);
        sc.nextLine();
    }

    public static void clearScreen() {
        // Bersihkan layar (works di terminal yang support ANSI)
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void divider() {
        System.out.println("  " + "─".repeat(50));
    }
}
