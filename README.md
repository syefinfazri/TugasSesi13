# Tugas Praktikum Sesi 13 – Graph & Algoritma Floyd Warshall

* **Nama:** Syefin Fazri Nugraha
* **NIM:** 20210040097
* **Kelas:** TI25F
* **Mata Kuliah:** Algoritma dan Struktur Data
* **Dosen Pengampu:** Shinta Ayuningtias, S.Kom., M.Kom

---

## Aktivitas 1 – Hasil Pengamatan

Pada aktivitas ini dilakukan pembuatan graph menggunakan **matriks ketetanggaan** dengan 4 simpul (vertex) dan bobot pada setiap sisi (edge).

**Hasil Pengamatan:**

* **Jumlah Vertex:** 4 (A, B, C, D)
* **Jumlah Edge:** 5
* **Apakah graph berbobot?**
  Ya, graph berbobot karena setiap sisi memiliki nilai jarak/bobot tertentu.

Graph direpresentasikan dalam bentuk matriks untuk memudahkan proses perhitungan jarak terpendek menggunakan algoritma Floyd–Warshall.

---

## Aktivitas 2 – Matriks Hasil Akhir Floyd–Warshall

Setelah algoritma Floyd–Warshall dijalankan hingga seluruh iterasi selesai, diperoleh matriks jarak terpendek antar semua pasangan vertex sebagai berikut:

```
0   5   8   6
5   0   3   1
8   3   0   1
6   1   1   0
```

**Penjelasan:**

* Setiap nilai pada matriks menunjukkan jarak terpendek dari satu vertex ke vertex lainnya.
* Contoh:
  Jarak terpendek dari A ke C adalah **8**, yang diperoleh melalui jalur A → B → C.

---

## Aktivitas 3 – Iterasi Floyd–Warshall

### Iterasi k = 0

Pada iterasi ini, vertex **A** digunakan sebagai vertex perantara.

```
0   5   9   INF
5   0   3   1
9   3   0   1
INF 1   1   0
```

**Pengamatan:**

* Belum terdapat perubahan jarak yang signifikan.
* Jalur melalui A belum memberikan jarak yang lebih pendek dibandingkan jalur langsung.

---

### Iterasi k = 1

Pada iterasi ini, vertex **B** digunakan sebagai vertex perantara.

```
0   5   8   6
5   0   3   1
8   3   0   1
6   1   1   0
```

**Pengamatan:**

* Terjadi pembaruan jarak:

  * A → C menjadi **8** (melalui B)
  * A → D menjadi **6** (melalui B)
* Iterasi ini mulai menunjukkan efektivitas algoritma dalam mencari jalur terpendek.

---

## Aktivitas 4 – Penjelasan Studi Kasus

Pada aktivitas ini, algoritma Floyd–Warshall diterapkan pada **studi kasus peta kampus mini** yang terdiri dari beberapa gedung (Rektorat, Fakultas, Perpustakaan, Laboratorium, dan Kantin).

**Penjelasan:**

* Setiap gedung direpresentasikan sebagai vertex.
* Jarak antar gedung direpresentasikan sebagai bobot edge.
* Algoritma Floyd–Warshall digunakan untuk menghitung jarak terpendek antar seluruh gedung.

**Kesimpulan Aktivitas 4:**

* Floyd–Warshall sangat efektif untuk menentukan rute tercepat antar semua lokasi.
* Cocok digunakan untuk sistem navigasi kampus, jaringan, dan pemetaan.
* Algoritma ini bekerja dengan membandingkan jalur langsung dan jalur tidak langsung melalui vertex lain.

---

## Kesimpulan Akhir

* Floyd–Warshall mampu menghitung jarak terpendek antar semua pasangan vertex.
* Graph berbobot dapat direpresentasikan dengan matriks ketetanggaan.
* Kompleksitas waktu algoritma ini adalah **O(n³)**.
* Cocok untuk graph berukuran kecil hingga menengah.
