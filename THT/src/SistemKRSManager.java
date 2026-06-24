class SistemKRSManager {
    private KoneksiBasisData db;

    public SistemKRSManager(KoneksiBasisData db) {
        this.db = db;
    }

    public double kalkulasiUKT(SkemaPerhitunganUKT skemaJalurMasuk) {
        return skemaJalurMasuk.hitungBiaya();
    }

    public void simpanKRSKeDatabase(String npmMahasiswa, String kodeMatkul) {
        db.bukaKoneksi();
        db.simpanRiwayatKRS(npmMahasiswa, kodeMatkul);
    }
}
