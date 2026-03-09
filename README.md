# 🛍️ TokoKu — Online Shop Product System (Java)

Aplikasi manajemen produk toko online berbasis **Java OOP** yang berjalan di terminal/konsol.

---

## 🚀 Cara Menjalankan di VS Code

### Langkah 1 — Install Extension Java
Buka VS Code → Extensions (Ctrl+Shift+X) → cari dan install:
> **Extension Pack for Java** (oleh Microsoft)

### Langkah 2 — Buka Folder Project
**File → Open Folder** → pilih folder **`tokoku-java`**

### Langkah 3 — Jalankan
Buka file `src/Main.java` → klik tombol **▶ Run** di pojok kanan atas.

---

### Alternatif: Jalankan via Terminal

```bash
# 1. Masuk ke folder project
cd tokoku-java

# 2. Compile semua file Java
javac -d out -sourcepath src src/Main.java

# 3. Jalankan program
java -cp out Main
```

---

## 📁 Struktur Project

```
tokoku-java/
└── src/
    ├── Main.java                  ← Entry point, menu utama
    ├── models/
    │   ├── Product.java           ← Class Product (OOP)
    │   ├── ProductInventory.java  ← Class Inventory (OOP)
    │   └── Cart.java              ← Class Cart / Keranjang
    └── ui/
        ├── MenuHelper.java        ← Helper input/output & warna
        ├── AdminMenu.java         ← Menu mode Admin
        └── ShopMenu.java          ← Menu mode Belanja
```

---

## 🏗️ Arsitektur OOP

### Class `Product`
| Method | Keterangan |
|---|---|
| `addStock(qty)` | Tambah stok |
| `sell(qty)` | Jual & kurangi stok |
| `buy(qty)` | Beli dari sisi pembeli |
| `applyDiscount(pct)` | Set diskon 0–100% |
| `checkAvailability(qty)` | Cek ketersediaan stok |
| `displayDetails()` | Tampilkan detail produk |
| `getFinalPrice()` | Harga setelah diskon |

### Class `ProductInventory`
| Method | Keterangan |
|---|---|
| `addProduct(...)` | Daftarkan produk baru |
| `getProduct(id)` | Ambil produk by ID |
| `runAction(...)` | Eksekusi aksi ke produk |
| `getAllProducts()` | Ambil semua produk |
| `displayAllProducts()` | Tampilkan tabel produk |
| `displayStats()` | Statistik inventaris |
| `displayLog()` | Riwayat aktivitas |

### Class `Cart`
| Method | Keterangan |
|---|---|
| `addItem(id, qty)` | Tambah produk ke keranjang |
| `removeItem(id)` | Kurangi 1 unit dari keranjang |
| `clear()` | Kosongkan keranjang |
| `getTotal(inventory)` | Hitung total harga |
| `display(inventory)` | Tampilkan isi keranjang |

---

## ✨ Fitur

### Mode Admin (⚙️)
- Lihat semua produk dalam tabel
- Detail produk lengkap
- Tambah stok
- Jual produk
- Beri diskon
- Tambah produk baru
- Riwayat aktivitas

### Mode Belanja 🛍️
- Lihat katalog produk tersedia
- Tambah produk ke keranjang
- Lihat & kelola keranjang
- Checkout dengan struk belanja
