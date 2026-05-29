public class Motor extends Kendaraan {

    private String jenisTransmisi;

    public Motor(String kode,
                 String nama,
                 double harga,
                 String transmisi) {

        super(kode, nama, harga);

        this.jenisTransmisi = transmisi;
    }

    public String getJenisTransmisi() {
        return jenisTransmisi;
    }

    @Override
    public double hitungBiayaDasar(int lamaSewa) {

        double total =
                lamaSewa * getHargaSewaPerHari();

        if (jenisTransmisi
                .equalsIgnoreCase("matik")) {

            total += (10000 * lamaSewa);
        }

        return total;
    }

    @Override
    public void tampilInfo() {

        System.out.println(
                "[MOTOR] "
                + getKodeKendaraan()
                + " | " + getNamaKendaraan()
                + " | Transmisi : "
                + jenisTransmisi
                + " | Harga : Rp"
                + getHargaSewaPerHari()
                + " | Status : "
                + (isTersedia()
                ? "Tersedia"
                : "Disewa"));
    }
}