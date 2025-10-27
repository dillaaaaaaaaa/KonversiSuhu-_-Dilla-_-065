# 🌡️ Aplikasi Konversi Suhu Sederhana (Java)

## 📘 Deskripsi
Program ini merupakan aplikasi **konversi suhu sederhana berbasis Java** yang memungkinkan pengguna untuk mengubah satuan suhu antara **Celsius**, **Fahrenheit**, dan **Kelvin**.  
Program dijalankan melalui terminal/console dengan input pilihan konversi dan nilai suhu.

---

## 🧩 Struktur Program

| **Kelas** | **Deskripsi** |
|------------|----------------|
| `Suhu` | Menyimpan nilai suhu yang dimasukkan oleh pengguna. |
| `KonversiUtil` | Berisi method statis untuk melakukan konversi suhu antar satuan. |
| `KonversiSuhuApp` | Kelas utama yang menampilkan menu, menerima input, memproses konversi, dan menampilkan hasil. |

---

## 🧱 Detail Kelas & Method

### 🔹 **Kelas: `Suhu`**
| **Atribut / Method** | **Tipe** | **Deskripsi** |
|----------------------|-----------|----------------|
| `private double nilai` | Atribut | Menyimpan nilai suhu yang dimasukkan. |
| `getNilai()` | Method | Mengambil nilai suhu dari objek. |
| `setNilai(double nilai)` | Method | Mengatur nilai suhu pada objek. |

---

### 🔹 **Kelas: `KonversiUtil`**
| **Atribut / Method** | **Tipe** | **Deskripsi** |
|----------------------|-----------|----------------|
| `public static final double KELVIN_OFFSET` | Konstanta | Nilai offset antara Celsius dan Kelvin (`273.15`). |
| `celsiusToFahrenheit(double c)` | Method Statis | Mengonversi suhu dari Celsius ke Fahrenheit. |
| `celsiusToKelvin(double c)` | Method Statis | Mengonversi suhu dari Celsius ke Kelvin. |
| `fahrenheitToCelsius(double f)` | Method Statis | Mengonversi suhu dari Fahrenheit ke Celsius. |
| `kelvinToCelsius(double k)` | Method Statis | Mengonversi suhu dari Kelvin ke Celsius. |

---

### 🔹 **Kelas: `KonversiSuhuApp`**
| **Method** | **Deskripsi** |
|-------------|----------------|
| `main(String[] args)` | Method utama yang menjalankan seluruh program (menampilkan menu, menerima input, melakukan konversi). |
| `tampilkanHasil(double nilaiAwal, String dari, double hasil, String ke)` | Menampilkan hasil konversi dalam format rapi ke konsol. |

---

## ⚙️ Cara Menjalankan Program

1. Pastikan Java sudah terinstal di komputer kamu.  
   Cek dengan perintah:
   ```bash
   java -version

## 💻 Contoh Output Program
=== Program Konversi Suhu Sederhana ===
1. Celsius ke Fahrenheit
2. Celsius ke Kelvin
3. Fahrenheit ke Celsius
4. Kelvin ke Celsius
   Pilih (1-4): 1
   Masukkan nilai suhu: 30

Hasil konversi: 30.00° Celsius = 86.00° Fahrenheit

## 🧮 Rumus Konversi yang Digunakan

| **Dari**   | **Ke**     | **Rumus**          |
| ---------- | ---------- | ------------------ |
| Celsius    | Fahrenheit | `(c * 9 / 5) + 32` |
| Celsius    | Kelvin     | `c + 273.15`       |
| Fahrenheit | Celsius    | `(f - 32) * 5 / 9` |
| Kelvin     | Celsius    | `k - 273.15`       |

## 👩‍💻 Identitas Pembuat

| **Nama**               | **Keterangan**                             |
| ---------------------- | ------------------------------------------ |
| **Nama**               | Dilla                                      |
| **Mata Kuliah**        | Pemrograman Berorientasi Objek (PBO)       |
| **Tugas**              | Tugas 1 — Aplikasi Sederhana Konversi Suhu |
| **Bahasa Pemrograman** | Java                                       |

