// Sama seperti KelasTeori, kelas KKN juga tidak memiliki kegiatan
// laboratorium sehingga cukup mengimplementasikan KontrakMataKuliah saja.
class KelasKKN implements KontrakMataKuliah {
    private String namaMatkul;

    public KelasKKN(String namaMatkul) {
        this.namaMatkul = namaMatkul;
    }

    @Override
    public void daftarKelas() {
        System.out.println("Registrasi kelas KKN: " + namaMatkul);
    }
}
