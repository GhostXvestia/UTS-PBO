public class AplikasiMadiunJek {
    public static void main(String[] args) {
        LayananTransportasi[] daftarLayanan = new LayananTransportasi[2];

        daftarLayanan[0] = new MadiunMotor("Budi Santoso", 15.0, 20000);
        daftarLayanan[1] = new MadiunMobil("Siti Aminah", 13.5, 100000);

        for (LayananTransportasi layanan : daftarLayanan) {
            if (layanan instanceof MadiunMotor) {
                ((MadiunMotor) layanan).prosesTransaksi();
            } else if (layanan instanceof MadiunMobil) {
                ((MadiunMobil) layanan).prosesTransaksi();
            }
        }
    }
}