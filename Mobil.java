public class Mobil extends Kendaraan {

    private int jumlahKursi;

    public Mobil(String kode,
                 String nama,
                 double harga,
                 int kursi) {

        super(kode, nama, harga);

        this.jumlahKursi = kursi;
    }

    public int getJumlahKursi() {
        return jumlahKursi;
    }

    @Override
    public double hitungBiayaDasar(int lamaSewa) {

        double total =
                lamaSewa * getHargaSewaPerHari();

        if (jumlahKursi > 5) {
            total += 50000;
        }

        return total;
    }

    @Override
    public void tampilInfo() {

        System.out.println(
                "[MOBIL] "
                + getKodeKendaraan()
                + " | " + getNamaKendaraan()
                + " | Kursi : " + jumlahKursi
                + " | Harga : Rp"
                + getHargaSewaPerHari()
                + " | Status : "
                + (isTersedia()
                ? "Tersedia"
                : "Disewa"));
    }
}