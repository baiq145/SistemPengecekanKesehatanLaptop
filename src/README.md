# 💻 Sistem Pengecekan Kesehatan Laptop

Program sederhana berbasis **Java** yang berfungsi untuk **mengecek kondisi kesehatan laptop** berdasarkan data suhu CPU, kapasitas baterai, penggunaan RAM, dan kapasitas penyimpanan.  
Aplikasi ini akan memberikan hasil pemeriksaan secara otomatis dengan status “✅ normal” atau “⚠️ peringatan”.

---

## 🚀 Deskripsi Program
Aplikasi ini dibuat untuk membantu pengguna mengetahui kondisi laptop mereka melalui input sederhana.  
Dengan memanfaatkan konsep **Object-Oriented Programming (OOP)**, setiap komponen laptop seperti CPU, baterai, RAM, dan penyimpanan dicek menggunakan *method* terpisah agar lebih terstruktur dan mudah dirawat.

--- 

## 🧩 Fitur Utama
- Mengecek **suhu CPU** apakah normal atau terlalu panas.
- Mengecek **kondisi baterai** apakah lemah atau baik.
- Mengecek **penggunaan RAM** apakah tinggi atau normal.
- Mengecek **penyimpanan (storage)** apakah hampir penuh atau masih cukup.
- Menampilkan **laporan kesehatan laptop** secara lengkap dan mudah dibaca.

---

## 🧠 Konsep Pemrograman yang Diterapkan
| Konsep OOP | Implementasi |
|-------------|--------------|
| **Encapsulation** | Atribut `suhuCPU`, `baterai`, `ram`, dan `storage` dibuat private dan diinisialisasi melalui konstruktor. |
| **Method** | Terdapat beberapa method seperti `checkCpu()`, `checkBattery()`, `checkRam()`, `checkStorage()`, dan `showHealthReport()`. |
| **Conditional Logic** | Menggunakan operator ternary (`? :`) untuk menampilkan hasil pemeriksaan dengan cepat. |
| **User Interaction** | Menggunakan `Scanner` untuk input dari pengguna melalui terminal. |

---

## 🧮 Rumus / Logika Perhitungan
Pada bagian pengecekan, digunakan logika sederhana untuk membandingkan nilai input dengan ambang batas:

