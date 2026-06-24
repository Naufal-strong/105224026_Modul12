class KelasPraktikum implements KontrakMataKuliah, KontrakPraktikum {
    private String namaMatkul;

    public KelasPraktikum(String namaMatkul) {
        this.namaMatkul = namaMatkul;
    }

    @Override
    public void daftarKelas() {
        System.out.println("Registrasi kelas praktikum: " + namaMatkul);
    }

    @Override
    public void tugaskanAsistenLab() {
        System.out.println("Asisten lab ditugaskan untuk: " + namaMatkul);
    }

    @Override
    public void periksaAlatLab() {
        System.out.println("Peralatan praktikum diperiksa untuk: " + namaMatkul);
    }
}
