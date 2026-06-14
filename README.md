# OOP Java Tasks

Repository ini berisi latihan konsep Object-Oriented Programming dalam Java:

1. Encapsulation
2. Inheritance
3. Polymorphism

Setiap folder memiliki file `Main.java` yang bisa dijalankan secara terpisah.

## 1. Encapsulation

Encapsulation adalah proses membungkus data dan method ke dalam sebuah class, lalu membatasi akses langsung dari luar class. Pada contoh ini, variabel `namaPemilik`, `saldo`, dan `pin` dibuat `private`, sehingga hanya bisa diakses melalui method `public`.

File:

```text
encapsulation/Main.java
```

Output:

```text
Pemilik rekening: Andi
Setor berhasil: Rp200000.0
PIN salah! Penarikan gagal.
Penarikan berhasil: Rp150000.0
Saldo akhir: Rp550000.0
```

Kesimpulan:

Dengan encapsulation, data menjadi lebih aman karena tidak bisa diubah sembarangan dari luar class.

## 2. Inheritance

Inheritance adalah pewarisan atribut dan method dari superclass ke subclass. Pada contoh ini, class `Mobil` mewarisi atribut `merk` dan `tahun` serta method `tampilkanInfo()` dari class `Kendaraan`.

File:

```text
inheritance/Main.java
```

Output:

```text
Contoh Inheritance
Merk: Toyota
Tahun: 2022
Jumlah pintu: 4
```

Kesimpulan:

Dengan inheritance, subclass dapat menggunakan kembali kode dari superclass dan menambahkan atribut atau method khusus.

## 3. Polymorphism

Polymorphism adalah kemampuan method dengan nama yang sama untuk memiliki proses yang berbeda. Pada contoh ini terdapat:

- Overloading: method `tambah()` memiliki nama sama, tetapi parameter berbeda.
- Overriding: method `hitungLuas()` digunakan ulang di subclass dengan proses berbeda.

File:

```text
polymorphism/Main.java
```

Output:

```text
Contoh Polymorphism - Overloading
Hasil tambah 2 angka: 8
Hasil tambah 3 angka: 10

Contoh Polymorphism - Overriding
Luas persegi: 16
Luas persegi panjang: 18
```

Kesimpulan:

Dengan polymorphism, program menjadi lebih fleksibel karena method yang sama dapat menjalankan proses berbeda sesuai objek atau parameter yang digunakan.

## Cara Menjalankan di Eclipse

1. Buka Eclipse.
2. Buat Java Project baru.
3. Buat package atau folder untuk setiap tugas.
4. Salin kode `Main.java` dari salah satu folder.
5. Klik kanan file `Main.java`.
6. Pilih `Run As > Java Application`.

## Cara Upload ke GitHub

```bash
git init
git add .
git commit -m "Add OOP Java tasks"
git branch -M main
git remote add origin https://github.com/username/oop-java-tasks.git
git push -u origin main
```

Ganti `username` dengan username GitHub kamu.
