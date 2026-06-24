import java.util.List;
public class Main {
    public static void main(String[] args) {

        KoneksiBasisData db = new CloudNoSQLKoneksiBasisData();
        SistemKRSManager krsManager = new SistemKRSManager(db);

        PemeriksaPrasyaratAkademik pemeriksa = new PemeriksaPrasyaratAkademik();
        PencetakDokumenKRS pencetak = new PencetakDokumenKRS();

        String npm = "105224029";
        String kodeMatkul = "CS301";

        if (pemeriksa.periksaKelayakan(npm, kodeMatkul)) {
            pencetak.cetakDraf(npm, kodeMatkul);
            krsManager.simpanKRSKeDatabase(npm, kodeMatkul);
        }

        double ukt = krsManager.kalkulasiUKT(new UKTJalurMBKM());
        System.out.println("Tagihan UKT jalur MBKM: " + ukt);
        List<KontrakMataKuliah> daftarMatkul = List.of(
                new KelasTeori("Rekayasa Perangkat Lunak"),
                new KelasPraktikum("Praktikum Basis Data"),
                new KelasKKN("Kuliah Kerja Nyata")
        );
        for (KontrakMataKuliah matkul : daftarMatkul) {
            matkul.daftarKelas();
        }
    }
}
