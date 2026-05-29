import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args)
            throws IOException {

        BufferedReader input =
                new BufferedReader(
                        new InputStreamReader(
                                System.in));

        GoDriveRentalSystem rental =
                new GoDriveRentalSystem();

        rental.tambahKendaraan(
                new Mobil(
                        "MBL01",
                        "Toyota Avanza",
                        350000,
                        7));

        rental.tambahKendaraan(
                new Motor(
                        "MTR01",
                        "Honda Vario",
                        100000,
                        "matik"));

        int pilih;

        do {

            System.out.println(
                    "\n===== MENU GO DRIVE RENTAL =====");

            System.out.println(
                    "1. Tambah Kendaraan");

            System.out.println(
                    "2. Tampilkan Daftar Armada");

            System.out.println(
                    "3. Sewa Kendaraan");

            System.out.println(
                    "4. Kembalikan Kendaraan");

            System.out.println(
                    "5. Keluar");

            System.out.print(
                    "Pilih menu : ");

            pilih =
                    Integer.parseInt(
                            input.readLine());

            switch (pilih) {

                case 1:

                    System.out.print(
                            "Jenis kendaraan (mobil/motor) : ");

                    String jenis =
                            input.readLine();

                    System.out.print(
                            "Kode kendaraan : ");

                    String kode =
                            input.readLine();

                    System.out.print(
                            "Nama kendaraan : ");

                    String nama =
                            input.readLine();

                    System.out.print(
                            "Harga sewa per hari : ");

                    double harga =
                            Double.parseDouble(
                                    input.readLine());

                    if (jenis.equalsIgnoreCase(
                            "mobil")) {

                        System.out.print(
                                "Jumlah kursi : ");

                        int kursi =
                                Integer.parseInt(
                                        input.readLine());

                        rental.tambahKendaraan(
                                new Mobil(
                                        kode,
                                        nama,
                                        harga,
                                        kursi));

                    } else {

                        System.out.print(
                                "Jenis transmisi : ");

                        String transmisi =
                                input.readLine();

                        rental.tambahKendaraan(
                                new Motor(
                                        kode,
                                        nama,
                                        harga,
                                        transmisi));
                    }

                    System.out.println(
                            "Kendaraan berhasil ditambahkan!");

                    break;

                case 2:

                    rental.tampilkanDaftarKendaraan();

                    break;

                case 3:

                    try {

                        System.out.print(
                                "Masukkan kode kendaraan : ");

                        String kodeSewa =
                                input.readLine();

                        System.out.print(
                                "Lama sewa : ");

                        int lama =
                                Integer.parseInt(
                                        input.readLine());

                        System.out.print(
                                "Member VIP? (y/n) : ");

                        String vipInput =
                                input.readLine();

                        boolean vip =
                                vipInput.equalsIgnoreCase(
                                        "y");

                        rental.sewaKendaraan(
                                kodeSewa,
                                lama,
                                vip);

                    } catch (
                            KendaraanTidakTersediaException e) {

                        System.out.println(
                                "ERROR : "
                                + e.getMessage());
                    }

                    break;

                case 4:

                    System.out.print(
                            "Masukkan kode kendaraan : ");

                    String kodeKembali =
                            input.readLine();

                    rental.kembalikanKendaraan(
                            kodeKembali);

                    break;

                case 5:

                    System.out.println(
                            "Program selesai.");

                    break;

                default:

                    System.out.println(
                            "Menu tidak tersedia!");
            }

        } while (pilih != 5);
    }
}