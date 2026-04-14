public class MadiunMobil extends LayananTransportasi {

    public MadiunMobil(String namaDriver, double jarak, double saldoUser) {
        super(namaDriver, jarak, saldoUser);
    }

    @Override
    public double hitungTarif() {
        int duaDigitNIM = 12; 
        double biayaAdmin = 3000 + (duaDigitNIM * 100);
        return (5000 * jarak) + biayaAdmin;
    }

    public void prosesTransaksi() {
        System.out.println("Transaksi oleh Leo Rhamanata - [254311012]");
        
        double totalTarif = hitungTarif();
        if (saldoUser >= totalTarif) {
            double sisaSaldo = saldoUser - totalTarif;
            System.out.println("Detail Transaksi (Mobil):");
            System.out.println("- Driver: " + namaDriver);
            System.out.println("- Jarak: " + jarak + " km");
            System.out.println("- Total Bayar: Rp " + totalTarif);
            System.out.println("- Sisa Saldo: Rp " + sisaSaldo);
        } else {
            System.out.println("Gagal: Saldo tidak mencukupi untuk perjalanan ini!");
        }
        System.out.println("---------------------------------------");
    }
}