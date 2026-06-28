# Proyek Akhir Pemrograman Berbasis Objek 1

Proyek ini adalah contoh sederhana aplikasi pengolahan data transaksi menggunakan Java sebagai tugas akhir dari mata kuliah pemrograman berbasis objek 1.

## Deskripsi

Aplikasi ini menerima input berupa nama pembeli dan kode transaksi atau voucher, dan memberikan output berupa informasi detail dari voucher tersebut seperti tahun rilis game, kode jenis platform, program diskon, dan nomor seri transaksi.

Aplikasi ini mengimplementasikan beberapa konsep penting dalam pemrograman berorientasi objek (OOP) seperti Class, Object, Atribut, Method Constructor, Method Mutator, Method Accessor, Encapsulation, Inheritance, Overloading, Overriding, Seleksi, Perulangan, IO Sederhana, Array, dan Error Handling.

## Penjelasan Kode

Berikut adalah bagian kode yang relevan dengan konsep OOP yang dijelaskan:

1. **Class** adalah template atau blueprint dari object. Pada kode ini, `Game`, `GamePremium`, dan `TokoGameVirtual` adalah contoh dari class.

```java
public class Game {
    ...
}

public class GamePremium extends Game {
    ...
}

public class TokoGameVirtual {
    ...
}
```

2. **Object** adalah instance dari class. Pada kode ini, `katalog[i] = new GamePremium(namaGame, kodeVoucher);` adalah contoh pembuatan object.

```java
katalog[i] = new GamePremium(namaGame, kodeVoucher);
```

3. **Atribut** adalah variabel yang ada dalam class. Pada kode ini, `namaGame` dan `kodeVoucher` adalah contoh atribut.

```java
String namaGame;
String kodeVoucher;
```

4. **Constructor** adalah method yang pertama kali dijalankan pada saat pembuatan object. Pada kode ini, constructor ada di dalam class `Game` dan `GamePremium`.

```java
public Game(String namaGame, String kodeVoucher) {
    this.namaGame = namaGame;
    this.kodeVoucher = kodeVoucher;
}

public GamePremium(String namaGame, String kodeVoucher) {
    super(namaGame, kodeVoucher);
}
```

5. **Mutator** atau setter digunakan untuk mengubah nilai dari suatu atribut. Pada kode ini, `setNamaGame` dan `setKodeVoucher` adalah contoh method mutator.

```java
public void setNamaGame(String namaGame) {
    this.namaGame = namaGame;
}

public void setKodeVoucher(String kodeVoucher) {
    this.kodeVoucher = kodeVoucher;
}
```

6. **Accessor** atau getter digunakan untuk mengambil nilai dari suatu atribut. Pada kode ini, `getNamaGame`, `getKodeVoucher`, `getTahunRilis`, `getPlatform`, `getDiskon`, dan `getNoSeri` adalah contoh method accessor.

```java
public String getNamaGame() {
    return namaGame;
}

public String getKodeVoucher() {
    return kodeVoucher;
}
```

7. **Encapsulation** adalah konsep menyembunyikan data dengan membuat atribut menjadi private dan hanya bisa diakses melalui method. Pada kode ini, atribut `namaGame` dan `kodeVoucher` dienkapsulasi dan hanya bisa diakses melalui method getter dan setter.

```java
private String namaGame;
private String kodeVoucher;
```

8. **Inheritance** adalah konsep di mana sebuah class bisa mewarisi property dan method dari class lain. Pada kode ini, `GamePremium` mewarisi `Game` dengan sintaks `extends`.

```java
public class GamePremium extends Game {
    ...
}
```

9. **Polymorphism** adalah konsep di mana sebuah nama dapat digunakan untuk merujuk ke beberapa tipe atau bentuk objek berbeda. Ini memungkinkan metode-metode dengan nama yang sama untuk berperilaku berbeda tergantung pada tipe objek yang mereka manipulasi, polymorphism bisa berbentuk Overloading ataupun Overriding. Pada kode ini, method `displayInfo(String)` di `Game` merupakan overloading method `displayInfo` dan `displayInfo` di `GamePremium` merupakan override dari method `displayInfo` di `Game`.

```java
public String displayInfo(String status) {
    return displayInfo() + "\nStatus Pembayaran: " + status;
}

@Override
public String displayInfo() {
    ...
}
```

10. **Seleksi** adalah statement kontrol yang digunakan untuk membuat keputusan berdasarkan kondisi. Pada kode ini, digunakan seleksi `if else` dalam method `getPlatform` dan seleksi `switch` dalam method `getDiskon`.

```java
public String getPlatform() {
    if(getKodeVoucher().substring(2, 4).equals("10")){
        return "PC Steam";
    } else {
        return "Console / Playstation Network";
    }
}

public String getDiskon() {
    switch(getKodeVoucher().substring(4, 6)) {
        case "01":
            return "Diskon Flash Sale 20%";
        case "02":
            return "Diskon Bundling Akhir Tahun 50%";
        default:
            return "Harga Normal (Tanpa Diskon)";
    }
}
```

11. **Perulangan** adalah statement kontrol yang digunakan untuk menjalankan blok kode berulang kali. Pada kode ini, digunakan loop `for` untuk meminta input transaksi dan menampilkan data katalog produk.

```java
for (int i = 0; i < katalog.length; i++) {
    ...
}
```

12. **Input Output Sederhana** digunakan untuk menerima input dari user dan menampilkan output ke user. Pada kode ini, digunakan class `Scanner` untuk menerima input dan method `System.out.println` untuk menampilkan output struk belanja.

```java
Scanner scanner = new Scanner(System.in);
System.out.print("Masukkan Nama Game ke-" + (i + 1) + ": ");
String namaGame = scanner.nextLine();

System.out.println("\nData Transaksi Game Virtual:");
System.out.println(itemGame.displayInfo());
```

13. **Array** adalah struktur data yang digunakan untuk menyimpan beberapa nilai dalam satu variabel. Pada kode ini, `GamePremium[] katalog = new GamePremium[2];` adalah contoh penggunaan array.

```java
GamePremium[] katalog = new GamePremium[2];
```

14. **Error Handling** digunakan untuk menangani error yang mungkin terjadi saat runtime. Pada kode ini, digunakan `try catch` untuk menangani error jika terjadi kesalahan input atau kegagalan sistem transaksi.

```java
try {
    // kode yang kemungkinan memicu exception / crash
} catch (Exception e) {
    System.out.println("Error Transaksi: " + e.getMessage());
}
```

## Usulan nilai

| No  | Materi         |  Nilai  |
| :-: | -------------- | :-----: |
|  1  | Class          |    5    |
|  2  | Object         |    5    |
|  3  | Atribut        |    5    |
|  4  | Constructor    |    5    |
|  5  | Mutator        |    5    |
|  6  | Accessor       |    5    |
|  7  | Encapsulation  |    5    |
|  8  | Inheritance    |    5    |
|  9  | Polymorphism   |   10    |
| 10  | Seleksi        |    5    |
| 11  | Perulangan     |    5    |
| 12  | IO Sederhana   |   10    |
| 13  | Array          |   15    |
| 14  | Error Handling |   15    |
|     | **TOTAL**      | **100** |

## Pembuat

Nama: Darmawan
NPM: 2410010554
