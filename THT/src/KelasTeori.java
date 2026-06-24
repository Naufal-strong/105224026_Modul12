class KelasTeori implements KontrakMataKuliah {
    private String namaMatkul;

    public KelasTeori(String namaMatkul) {
        this.namaMatkul = namaMatkul;
    }

    @Override
    public void daftarKelas() {
        System.out.println("Registrasi kelas teori: " + namaMatkul);
    }
}
