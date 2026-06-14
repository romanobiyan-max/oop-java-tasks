class RekeningBank {
    // Variabel dibuat private agar tidak bisa diakses langsung dari luar class.
    private String namaPemilik;
    private double saldo;
    private int pin;

    // Constructor untuk mengisi data awal rekening.
    public RekeningBank(String namaPemilik, double saldoAwal, int pin) {
        this.namaPemilik = namaPemilik;
        this.saldo = saldoAwal;
        this.pin = pin;
    }

    // Method public untuk mengambil nama pemilik rekening.
    public String getNamaPemilik() {
        return namaPemilik;
    }

    // Method public untuk melihat saldo dengan validasi PIN.
    public double getSaldo(int inputPin) {
        if (validasiPin(inputPin)) {
            return saldo;
        }

        System.out.println("PIN salah! Saldo tidak dapat ditampilkan.");
        return 0;
    }

    // Method public untuk menambah saldo.
    public void setor(double jumlah) {
        if (jumlah > 0) {
            saldo += jumlah;
            System.out.println("Setor berhasil: Rp" + jumlah);
        } else {
            System.out.println("Jumlah setor tidak valid.");
        }
    }

    // Method public untuk menarik saldo dengan validasi PIN.
    public void tarik(double jumlah, int inputPin) {
        if (!validasiPin(inputPin)) {
            System.out.println("PIN salah! Penarikan gagal.");
        } else if (jumlah <= 0) {
            System.out.println("Jumlah tarik tidak valid.");
        } else if (jumlah > saldo) {
            System.out.println("Saldo tidak cukup.");
        } else {
            saldo -= jumlah;
            System.out.println("Penarikan berhasil: Rp" + jumlah);
        }
    }

    // Method private hanya bisa digunakan di dalam class RekeningBank.
    private boolean validasiPin(int inputPin) {
        return inputPin == pin;
    }
}

public class Main {
    public static void main(String[] args) {
        RekeningBank rekening = new RekeningBank("Andi", 500000, 1234);

        System.out.println("Pemilik rekening: " + rekening.getNamaPemilik());
        rekening.setor(200000);
        rekening.tarik(100000, 1111);
        rekening.tarik(150000, 1234);
        System.out.println("Saldo akhir: Rp" + rekening.getSaldo(1234));
    }
}
