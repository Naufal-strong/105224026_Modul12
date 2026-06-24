class MySQLKoneksiBasisData implements KoneksiBasisData {
    @Override
    public void bukaKoneksi() {
        System.out.println("Menghubungkan ke server MySQL kampus...");
    }

    @Override
    public void simpanRiwayatKRS(String npmMahasiswa, String kodeMatkul) {
        System.out.println("KRS NPM " + npmMahasiswa + " untuk matkul [" + kodeMatkul
                + "] tersimpan ke tabel MySQL.");
    }
}
