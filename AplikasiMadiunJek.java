public class AplikasiMadiunJek {
    public static void main(String[] args) {
        LayananTransportasi[] daftarLayanan = new LayananTransportasi[2];

        // 1 Objek Motor dan 1 Objek Mobil
        daftarLayanan[0] = new MadiunMotor("Budi Santoso", 5.0, 20000);
        daftarLayanan[1] = new MadiunMobil("Siti Aminah", 10.0, 100000);

        for (LayananTransportasi layanan : daftarLayanan) {
            if (layanan instanceof MadiunMotor) {
                ((MadiunMotor) layanan).prosesTransaksi();
            } else if (layanan instanceof MadiunMobil) {
                ((MadiunMobil) layanan).prosesTransaksi();
            }
        }
    }
}