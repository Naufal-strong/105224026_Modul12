public class StrukTeks implements FormatterStruk {

    @Override
    public void cetak(
        String namaPenumpang,
        String nik,
        Kereta kereta,
        int jumlahTiket
    ) {

        System.out.println("\n TIKET BERHASIL DIPESAN");
        System.out.println("Nama       : " + namaPenumpang);
        System.out.println("NIK        : " + nik);
        System.out.println("Kereta     : " + kereta.getNamaKereta());
        System.out.println("Rute       : " + kereta.getRute());
        System.out.println("Jumlah     : " + jumlahTiket + " tiket");
        System.out.println("Sisa Kursi : " + kereta.getSisaKursi());
    }
}