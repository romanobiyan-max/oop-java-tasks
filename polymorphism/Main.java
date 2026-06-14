// Superclass dengan method yang akan dioverride oleh subclass.
class BangunDatar {
    public void hitungLuas() {
        System.out.println("Menghitung luas bangun datar.");
    }
}

class Persegi extends BangunDatar {
    private int sisi;

    public Persegi(int sisi) {
        this.sisi = sisi;
    }

    // Dynamic binding atau overriding: method sama, class berbeda.
    @Override
    public void hitungLuas() {
        int luas = sisi * sisi;
        System.out.println("Luas persegi: " + luas);
    }
}

class PersegiPanjang extends BangunDatar {
    private int panjang;
    private int lebar;

    public PersegiPanjang(int panjang, int lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    // Dynamic binding atau overriding: method sama, class berbeda.
    @Override
    public void hitungLuas() {
        int luas = panjang * lebar;
        System.out.println("Luas persegi panjang: " + luas);
    }
}

class Kalkulator {
    // Static binding atau overloading: nama method sama, parameter berbeda.
    public int tambah(int a, int b) {
        return a + b;
    }

    public int tambah(int a, int b, int c) {
        return a + b + c;
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Contoh Polymorphism - Overloading");
        Kalkulator kalkulator = new Kalkulator();
        System.out.println("Hasil tambah 2 angka: " + kalkulator.tambah(5, 3));
        System.out.println("Hasil tambah 3 angka: " + kalkulator.tambah(5, 3, 2));

        System.out.println();
        System.out.println("Contoh Polymorphism - Overriding");
        BangunDatar bangun1 = new Persegi(4);
        BangunDatar bangun2 = new PersegiPanjang(6, 3);

        bangun1.hitungLuas();
        bangun2.hitungLuas();
    }
}
