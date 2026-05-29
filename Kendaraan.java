public abstract class Kendaraan {

    private String kodeKendaraan;
    private String namaKendaraan;
    private double hargaSewaPerHari;
    private boolean tersedia;

    public Kendaraan(String kode,
                      String nama,
                      double harga) {

        this.kodeKendaraan = kode;
        this.namaKendaraan = nama;
        this.hargaSewaPerHari = harga;
        this.tersedia = true;
    }

    public String getKodeKendaraan() {
        return kodeKendaraan;
    }

    public String getNamaKendaraan() {
        return namaKendaraan;
    }

    public double getHargaSewaPerHari() {
        return hargaSewaPerHari;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean status) {
        this.tersedia = status;
    }

    public abstract double hitungBiayaDasar(int lamaSewa);

    public abstract void tampilInfo();
}