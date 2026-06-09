public class SistemReservasi {

    private RepositoryKereta repositoryKereta;
    private ValidatorPenumpang validator;
    private FormatterStruk formatter;

    public SistemReservasi(
        RepositoryKereta repositoryKereta,
        ValidatorPenumpang validator,
        FormatterStruk formatter
    ) {
        this.repositoryKereta = repositoryKereta;
        this.validator = validator;
        this.formatter = formatter;
    }

    public void pesanTiket(
        String kodeKereta,
        String nik,
        String namaPenumpang,
        int jumlahTiket
    ) throws RuteTidakDitemukanException, TiketHabisException {

        validator.validasi(nik);

        Kereta kereta = repositoryKereta.cariKereta(kodeKereta);

        if (kereta == null) {
            throw new RuteTidakDitemukanException(
                "Kode kereta tidak ditemukan!",
                kodeKereta
            );
        }

        if (jumlahTiket > kereta.getSisaKursi()) {
            throw new TiketHabisException(
                "Kursi tidak mencukupi!",
                kereta.getNamaKereta(),
                kereta.getSisaKursi()
            );
        }

        kereta.kurangiKursi(jumlahTiket);

        formatter.cetak(
            namaPenumpang,
            nik,
            kereta,
            jumlahTiket
        );
    }
}