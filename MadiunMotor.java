public class MadiunMotor extends LayananTransportasi {

    public MadiunMotor(String namaDriver, double jarak, double saldoUser) {
        super(namaDriver, jarak, saldoUser);
    }

    @Override
    public double hitungTarif() {
        return 2500 * jarak;
    }

    public void prosesTransaksi() {
        System.out.println("Transaksi oleh Leo Rhamanata - [254311012]"); 
        
        double totalTarif = hitungTarif();
        if (saldoUser >= totalTarif) {
            double sisaSaldo = saldoUser - totalTarif;
            System.out.println("Detail Transaksi:");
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