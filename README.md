# Kamus Mini Inggris–Indonesia

Aplikasi kamus mini berbasis Java untuk mencari arti kata dari bahasa Inggris ke bahasa Indonesia. Aplikasi dibuat menggunakan Java Swing dan struktur data `HashMap`.

## Penjelasan Fitur

Kamus Mini Inggris–Indonesia membantu pengguna mencari arti kata bahasa Inggris dengan cepat. Pengguna memasukkan kata pada kolom pencarian, lalu menekan tombol **Cari** untuk melihat terjemahannya.

### Pencarian kata

Aplikasi mencari kata yang dimasukkan pada data kamus. Kata bahasa Inggris berfungsi sebagai kunci (*key*), sedangkan terjemahan bahasa Indonesia menjadi nilai (*value*).

### Pencarian tanpa membedakan huruf besar dan kecil

Sebelum dicari, input dirapikan dengan menghapus spasi di awal dan akhir, lalu diubah menjadi huruf kecil. Jadi, penulisan seperti `Sky` dan `sky` akan dicari dengan cara yang sama.

### Menampilkan arti kata

Jika kata ditemukan, aplikasi menampilkan artinya pada jendela pencarian. Contohnya, kata `sky` menampilkan arti `langit`.

### Menangani kata yang tidak ditemukan

Jika kata tidak tersedia di dalam kamus, aplikasi menampilkan pesan **“Kata tidak ada di kamus”** agar pengguna mengetahui bahwa hasil pencarian tidak tersedia.

### Penyimpanan data dengan HashMap

Data kamus disimpan menggunakan `HashMap<String, String>`. 
Struktur ini memasangkan setiap kata bahasa Inggris dengan arti bahasa Indonesianya, dan memudahkan aplikasi mencari arti berdasarkan kata yang dimasukkan. Kamus berisi 100 pasangan kata.


## Struktur Program

- `Main.java` membuat jendela aplikasi, menerima kata yang dicari, dan menampilkan hasilnya.
- `KamusData.java` menyiapkan `HashMap<String, String>` yang berisi 100 pasangan kosakata Inggris–Indonesia.

## Struktur Data

`HashMap<String, String>` digunakan untuk menyimpan pasangan kata. Kata bahasa Inggris menjadi **key**, sedangkan arti bahasa Indonesianya menjadi **value**.

## Cara Menjalankan

1. Buka folder `kamusMini` di IntelliJ IDEA.
2. Buka `src/Main.java`.
3. Jalankan `Main`.

## Tampilan Aplikasi

!![Tampilan aplikasi Kamus Mini](docs/Tampilan-aplikasi.png)

## Anggota Kelompok

- Sheva Pradita Yudistira (090)
- Stiven Cahyono (100)