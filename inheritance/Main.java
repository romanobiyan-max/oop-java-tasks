// Superclass: class induk yang memiliki atribut dan method umum.
class Kendaraan {
    protected String merk;
    protected int tahun;

    public Kendaraan(String merk, int tahun) {
        this.merk = merk;
        this.tahun = tahun;
    }

    public void tampilkanInfo() {
        System.out.println("Merk: " + merk);
        System.out.println("Tahun: " + tahun);
    }
}

// Subclass: Mobil mewarisi atribut dan method dari class Kendaraan.
class Mobil extends Kendaraan {
    private int jumlahPintu;

    public Mobil(String merk, int tahun, int jumlahPintu) {
        // Keyword super digunakan untuk memanggil constructor superclass.
        super(merk, tahun);
        this.jumlahPintu = jumlahPintu;
    }

    // Method tambahan yang hanya dimiliki class Mobil.
    public void tampilkanDetailMobil() {
        tampilkanInfo();
        System.out.println("Jumlah pintu: " + jumlahPintu);
    }
}

public class Main {
    public static void main(String[] args) {
        Mobil mobil = new Mobil("Toyota", 2022, 4);

        System.out.println("Contoh Inheritance");
        mobil.tampilkanDetailMobil();
    }
}
