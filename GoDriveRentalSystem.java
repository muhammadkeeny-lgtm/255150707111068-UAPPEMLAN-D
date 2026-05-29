import java.util.ArrayList;

public class GoDriveRentalSystem {

    private ArrayList<Kendaraan>
            daftarKendaraan =
            new ArrayList<>();

    public void tambahKendaraan(
            Kendaraan kendaraan) {

        daftarKendaraan.add(kendaraan);
    }

    public void tampilkanDaftarKendaraan() {

        System.out.println(
                "\n===== DAFTAR ARMADA =====");

        for (Kendaraan k : daftarKendaraan) {

            k.tampilInfo();
        }
    }

    public void sewaKendaraan(
            String kode,
            int lamaSewa,
            boolean vip)

            throws KendaraanTidakTersediaException {

        for (Kendaraan k : daftarKendaraan) {

            if (k.getKodeKendaraan()
                    .equalsIgnoreCase(kode)) {

                if (!k.isTersedia()) {

                    throw new
                    KendaraanTidakTersediaException(
                    "Kendaraan sedang disewa!");
                }

                double total =
                        k.hitungBiayaDasar(
                                lamaSewa);

                if (vip) {

                    total =
                            total - (total * 0.1);
                }

                if (lamaSewa > 7) {

                    total =
                            total - (total * 0.05);
                }

                k.setTersedia(false);

                System.out.println(
                        "\n===== TRANSAKSI SEWA =====");

                System.out.println(
                        "Kendaraan : "
                        + k.getNamaKendaraan());

                System.out.println(
                        "Lama sewa : "
                        + lamaSewa
                        + " hari");

                System.out.println(
                        "Total biaya : Rp"
                        + total);

                return;
            }
        }

        System.out.println(
                "Kendaraan tidak ditemukan!");
    }

    public void kembalikanKendaraan(
            String kode) {

        for (Kendaraan k : daftarKendaraan) {

            if (k.getKodeKendaraan()
                    .equalsIgnoreCase(kode)) {

                k.setTersedia(true);

                System.out.println(
                        "Kendaraan berhasil dikembalikan!");

                return;
            }
        }

        System.out.println(
                "Kode kendaraan tidak ditemukan!");
    }
}