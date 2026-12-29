# Kamus Mini

Aplikasi GUI Java (Swing) untuk menerjemahkan kata Inggris ke Indonesia menggunakan `java.util.HashMap`.
Tugas mata kuliah Struktur Data, Pertemuan 12.

## Anggota Kelompok
Rayhan Gharino Syuhadi
202510370110139

## Cara Menjalankan
```
javac -d out src/*.java
java -cp out KamusMini
```

## Fitur
### 1. Tampilan utama
Berisi kolom Kata, kolom Terjemahan (hanya baca), tombol Terjemahkan, dan jumlah kosakata.

![Tampilan awal](screenshots/1-awal.png)

### 2. Mencari arti kata
Ketik kata lalu klik **Terjemahkan** atau tekan Enter. Huruf besar/kecil dan spasi di tepi diabaikan.

![Hasil terjemahan](screenshots/2-hasil.png)

### 3. Penanganan Exception
Jika `get(k)` bernilai `null`, program melempar `KataTidakDitemukanException`, menangkapnya, lalu
menampilkan peringatan **Kata tidak ada di kamus**. Input kosong juga diberi peringatan.

![Peringatan](screenshots/3-peringatan.png)

## Struktur Data
Kata Inggris menjadi *key* dan artinya menjadi *value*. Data dimasukkan dengan `put()` dan dicari
dengan `get()`, rata-rata O(1).

## Struktur Berkas
- `src/Kamus.java`: data kosakata dan pencarian
- `src/KataTidakDitemukanException.java`: exception buatan sendiri
- `src/KamusMini.java`: tampilan GUI
