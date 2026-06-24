// Implementasi baru yang memenuhi tuntutan Rektorat untuk migrasi
// infrastruktur menuju Cloud NoSQL agar sistem tidak down saat
// puncak war KRS. Cukup ditambahkan sebagai kelas baru tanpa
// menyentuh satu baris pun kode MySQLKoneksiBasisData.
class CloudNoSQLKoneksiBasisData implements KoneksiBasisData {
    @Override
    public void bukaKoneksi() {
        System.out.println("Menghubungkan ke Cloud NoSQL Cluster...");
    }

    @Override
    public void simpanRiwayatKRS(String npmMahasiswa, String kodeMatkul) {
        System.out.println("Dokumen KRS NPM " + npmMahasiswa + " untuk matkul [" + kodeMatkul
                + "] berhasil masuk ke Cloud NoSQL Cluster.");
    }
}
